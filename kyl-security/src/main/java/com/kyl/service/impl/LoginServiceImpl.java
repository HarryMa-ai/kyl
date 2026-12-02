package com.kyl.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONUtil;
import com.kyl.constant.UserCacheConstant;
import com.kyl.dto.LoginDto;
import com.kyl.exception.BaseException;
import com.kyl.properties.JwtTokenManagerProperties;
import com.kyl.service.LoginService;
import com.kyl.service.ResourceService;
import com.kyl.service.RoleService;
import com.kyl.utils.JwtUtil;
import com.kyl.vo.ResourceVo;
import com.kyl.vo.RoleVo;
import com.kyl.vo.UserAuth;
import com.kyl.vo.UserVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * @author WanJl
 * @version 1.0
 * @title LoginServiceImpl
 * @description
 * @create 2026/1/23
 */
@Service
public class LoginServiceImpl implements LoginService {
    @Resource
    private AuthenticationManager authenticationManager;
    @Resource
    private RoleService roleService;
    @Resource
    private ResourceService resourceService;
    @Autowired
    JwtTokenManagerProperties jwtTokenManagerProperties;
    @Autowired
    private StringRedisTemplate redisTemplate;

    @Override
    public UserVo login(LoginDto loginDto) {
        //1、认证管理器--认证用户，我们需要准备UserDetailsService来查询用户
        UsernamePasswordAuthenticationToken authenticationToken=new
                UsernamePasswordAuthenticationToken(loginDto.getUsername(),loginDto.getPassword());
        Authentication authenticate = authenticationManager.authenticate(authenticationToken);
        //2、判断是否校验成功
        if (!authenticate.isAuthenticated()){
            throw new BaseException("登录失败...Authentication校验失败");
        }
        //3、获取用户认证的信息
        UserAuth userAuth = (UserAuth) authenticate.getPrincipal();
        //将userAuth里面的属性赋值到UserVo对象中
        //BeanUtil.toBean(原对象，新对象类型.class)
        //这个方法是hutool工具库提供的一个根据已有对象创建目标对象的方法，并且把已有对象的所有属性，赋值到新对象的对应属性中。
        UserVo userVo = BeanUtil.toBean(userAuth, UserVo.class);

        //4、获取角色列表
        List<RoleVo> roleVoList = roleService.findRoleVoListByUserId(userVo.getId());
        userVo.setRoleList(roleVoList);
        //获取每个角色的label标记，返回set集合
        userVo.setRoleLabels(roleVoList.stream().map(RoleVo::getLabel).collect(Collectors.toSet()));

        //5、获取权限列表
        List<ResourceVo> resourceVoList = resourceService.findResourceListByUserId(userVo.getId());
        Set<String> requestPathSet = resourceVoList.stream()
                .filter(resourceVo -> resourceVo.getResourceType().equals("r")
                        || resourceVo.getResourceType().equals("m")
                        || resourceVo.getResourceType().equals("c")) //过滤出按钮、菜单、目录权限
                .map(ResourceVo::getRequestPath)    //获取请求路径
                .collect(Collectors.toSet());
        userVo.setResourceRequestPaths(requestPathSet);

        //6、重置密码为空字符串
        userVo.setPassword("");

        //7、存入到redis中  username:uuid
        String uuidToken = UUID.randomUUID().toString();
        userVo.setUserToken(uuidToken);
        Map<String,Object> claims=new HashMap<>();
        String userVoString = JSONUtil.toJsonStr(userVo);
        claims.put("userVo",userVoString);
        //8、生成token
        String jwtToken = JwtUtil.createJWT(
                jwtTokenManagerProperties.getBase64EncodedSecretKey(),
                jwtTokenManagerProperties.getTtl(),
                claims);

        //生成用户token的key
        String userTokenKey= UserCacheConstant.USER_TOKEN+userVo.getUsername();
        //生成过期时间
        long ttl=Long.valueOf(jwtTokenManagerProperties.getTtl()/1000);

        //9、将token和uuid存入redis
        redisTemplate.opsForValue().set(userTokenKey,uuidToken,ttl, TimeUnit.SECONDS);

        //10、把jwt存到redis中
        //生成JwtToken的key
        String jwtTokenKey= UserCacheConstant.JWT_TOKEN+uuidToken;
        redisTemplate.opsForValue().set(jwtTokenKey,jwtToken,ttl, TimeUnit.SECONDS);

        //返回vo
        return userVo;
    }
}
