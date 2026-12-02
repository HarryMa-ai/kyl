package com.kyl.security;


import com.alibaba.fastjson.JSONObject;
import com.kyl.constant.SecurityConstant;
import com.kyl.constant.UserCacheConstant;
import com.kyl.properties.JwtTokenManagerProperties;
import com.kyl.utils.EmptyUtil;
import com.kyl.utils.JwtUtil;
import com.kyl.utils.ObjectUtil;
import com.kyl.vo.UserVo;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.authorization.AuthorizationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.access.intercept.RequestAuthorizationContext;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

/**
 * @author WanJl
 * @version 1.0
 * @title JwtAuthorizationManager
 * @description 自定义的 JWT 认证授权管理器
 * @create 2026/1/26
 */
@Slf4j
@Component
public class JwtAuthorizationManager implements AuthorizationManager<RequestAuthorizationContext> {

    @Autowired
    private JwtTokenManagerProperties jwtTokenManagerProperties;
    @Autowired
    private StringRedisTemplate redisTemplate;

    @Override
    public AuthorizationDecision check(Supplier<Authentication> authentication, RequestAuthorizationContext requestAuthorizationContext) {
        //1、获取用户当前的请求路径
        //获取请求方式
        String method = requestAuthorizationContext.getRequest().getMethod();
        //获取请求路径
        String requestURI = requestAuthorizationContext.getRequest().getRequestURI();
        String  targetUrl = method + requestURI;
        log.info("用户请求路径为：{}",targetUrl);
        //2、获取请求中的认证后传递过来的userToken
        String userToken =requestAuthorizationContext.getRequest().getHeader(SecurityConstant.USER_TOKEN);
        log.info("用户请求的token为：{}",userToken);
        //3、判断userToken
        if (EmptyUtil.isNullOrEmpty(userToken)){
            return new AuthorizationDecision(false);    //返回403
        }
        //4、通过userToken获取jwt
        String jwtTokenKey = UserCacheConstant.JWT_TOKEN + userToken;
        //查询redis数据库中是否存在jwtTokenKey
        String jwtToken = redisTemplate.opsForValue().get(jwtTokenKey);
        log.info("用户请求的jwtToken为：{}",jwtToken);
        //5、判定如果jwtToken为空，则请求不合法
        if (EmptyUtil.isNullOrEmpty(jwtToken)){
            return new AuthorizationDecision(false);    //返回403
        }
        //6、校验jwtToken到底合不合法
        Claims claims = JwtUtil.parseJWT(jwtTokenManagerProperties.getBase64EncodedSecretKey(), jwtToken);
        log.info("解析后的claims为：{}",claims);
        if (ObjectUtil.isEmpty(claims)){
            //token失效
            return new AuthorizationDecision(false);    //返回403
        }
        //7、如果校验token通过，就获取userVo对象
        UserVo userVo = JSONObject.parseObject(String.valueOf(claims.get("userVo")), UserVo.class);

        log.info("用户信息为：{}",userVo);
        //8、校验redis中的userToken和前端传入的userToken是不是一致的，如果不一致，说明当前用户又再次登录了。当前登录的需要被剔除。
        String currentUserToken = redisTemplate.opsForValue().get(UserCacheConstant.USER_TOKEN + userVo.getUsername());
        //log.info("UserVo的userToken----{}",userVo.getUserToken());
        log.info("当前用户token为：{}",currentUserToken);
        if (!userToken.equals(currentUserToken)){
            return new AuthorizationDecision(false);    //返回403
        }

        //9、判断存活时间如果少于10分钟，就续期
        Long remainTime = redisTemplate.opsForValue().getOperations().getExpire(jwtTokenKey);
        if (remainTime.longValue()<=600){
            //jwt生成的token也会过期的，所以也需要重新生成token
            Map<String,Object> c=new HashMap<>();
            String userVoString = String.valueOf(claims.get("userVo"));
            c.put("userVo",userVoString);
            //jwtToken令牌颁布
            String newJwtToken = JwtUtil.createJWT(
                    jwtTokenManagerProperties.getBase64EncodedSecretKey(),
                    jwtTokenManagerProperties.getTtl(),
                    c);
            long ttl=Long.valueOf(jwtTokenManagerProperties.getTtl())/100;
            //更新jwtToken
            redisTemplate.opsForValue().set(jwtTokenKey,newJwtToken,ttl, TimeUnit.SECONDS);
            //更新过期时间
            redisTemplate.expire(UserCacheConstant.USER_TOKEN+userVo.getUsername(),ttl,TimeUnit.SECONDS);
        }
        //10、判断用户角色权限
        // 系统管理员（userType=0）拥有所有权限
        if ("0".equals(userVo.getUserType())) {
            log.info("系统管理员 {} 访问放行", userVo.getUsername());
            return new AuthorizationDecision(true);
        }
        // 角色标识包含 admin 也视为管理员，拥有所有权限
        Set<String> roleLabels = userVo.getRoleLabels();
        if (roleLabels != null && roleLabels.contains("admin")) {
            log.info("admin角色用户 {} 访问放行", userVo.getUsername());
            return new AuthorizationDecision(true);
        }
        // 获取用户拥有的按钮级权限路径集合
        Set<String> resourceRequestPaths = userVo.getResourceRequestPaths();
        log.info("用户 {} 的权限路径：{}", userVo.getUsername(), resourceRequestPaths);
        if (resourceRequestPaths != null && !resourceRequestPaths.isEmpty()) {
            AntPathMatcher pathMatcher = new AntPathMatcher();
            String requestUR = requestAuthorizationContext.getRequest().getRequestURI();
            for (String requestPath : resourceRequestPaths) {
                if (pathMatcher.match(requestPath, requestURI)
                        || pathMatcher.match(requestPath, targetUrl)) {
                    log.info("用户 {} 权限匹配成功：{} -> {}", userVo.getUsername(), requestPath, targetUrl);
                    return new AuthorizationDecision(true);
                }
            }
        }
        log.warn("用户 {} 无权限访问 {}", userVo.getUsername(), targetUrl);
        return new AuthorizationDecision(false);
    }
}
