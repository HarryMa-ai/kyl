package com.kyl.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.kyl.base.PageResponse;
import com.kyl.constant.SuperConstant;
import com.kyl.dto.UserDto;
import com.kyl.entity.User;
import com.kyl.entity.UserRole;
import com.kyl.mapper.UserMapper;
import com.kyl.properties.SecurityConfigProperties;
import com.kyl.service.UserRoleService;
import com.kyl.service.UserService;
import com.kyl.utils.BeanConv;
import com.kyl.utils.EmptyUtil;
import com.kyl.utils.NoProcessing;
import com.kyl.vo.RoleVo;
import com.kyl.vo.UserVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author WanJl
 * @version 1.0
 * @title UserServiceImpl
 * @description
 * @create 2026/1/26
 */
@Service
@Slf4j
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private RoleServiceImpl roleService;
    @Autowired
    private PasswordEncoder bCryptPasswordEncoder;
    @Autowired
    private SecurityConfigProperties securityConfigProperties;
    @Resource
    private UserRoleService userRoleService;

    @Override
    public UserVo findUserVoForLogin(String username) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        //封装条件
        queryWrapper.eq("username",username);
        User user = userMapper.selectOne(queryWrapper);
        //封装vo
        UserVo userVo = BeanUtil.toBean(user, UserVo.class);
        return userVo;
    }

    /**
     * 分页查询用户列表
     *
     * @param userDto  查询条件
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @return 用户列表
     */
    @Override
    public PageResponse<UserVo> findUserPage(UserDto userDto, Integer pageNum, Integer pageSize) {
        //1、判断部门编号是否为空
        if (!EmptyUtil.isNullOrEmpty(userDto.getDeptNo())){
            //不为空，则取部门编号
            String deptNo = NoProcessing.processString(userDto.getDeptNo());
            userDto.setDeptNo(deptNo);
        }
        //2、构建分页对象
        PageHelper.startPage(pageNum,pageSize);
        Page<List<UserVo>> userVoPage = userMapper.selectPageList(userDto);

        PageResponse<UserVo> pageResponse=PageResponse.of(userVoPage, UserVo.class);
        //3、装配角色
        if (!EmptyUtil.isNullOrEmpty(pageResponse.getRecords())){
            //3.1 获取用户id列表
            List<Long> userIdList = pageResponse.getRecords().stream().map(UserVo::getId).collect(Collectors.toList());
            //3.2 获取用户角色列表
            userIdList.stream().forEach(userId -> {
                //3.3 根据用户id查询角色列表
                List<RoleVo> roleVoList = roleService.findRoleVoListByUserId(userId);
                //3.4 封装角色列表
                pageResponse.getRecords().stream().filter(userVo -> userVo.getId().equals(userId)).forEach(userVo -> {
                    //封装角色列表
                    userVo.setRoleList(roleVoList);
                    //封装角色id列表
                    userVo.setRoleVoIds(roleVoList.stream().map(v->v.getId().toString()).collect(Collectors.toSet()));
                    //封装角色标识列表
                    userVo.setRoleLabels(roleVoList.stream().map(RoleVo::getLabel).collect(Collectors.toSet()));
                });
            });

        }
        log.info("查询用户列表成功----->{}",pageResponse.getRecords());

        return pageResponse;
    }

    /**
     * 保存用户
     *
     * @param userDto
     * @return
     */
    @Override
    @Transactional  //事务---数据库中的一个概念
    /*
        我们一次可能执行多条SQL语句，而是修改的SQL语句
        1---
        2----
        3----x
        4----
        5---
        事务是把n个步骤，合并为1步，这一步，必须完全成功，或者完全失败
        一个事务中5个步骤，必须全部成功，或全部失败
        只要有一个步骤失败了，其他的步骤立刻回滚。
     */
    public boolean saveUser(UserDto userDto) {
        //1、复制属性
        User user = BeanConv.toBean(userDto, User.class);
        user.setUsername(user.getEmail());
        user.setNickName(user.getRealName());
        String password = bCryptPasswordEncoder.encode(securityConfigProperties.getDefaultPassword());
        user.setPassword(password);
        //2、保存用户
        boolean flag = this.save(user);
        if (!flag)  throw new RuntimeException("保存用户失败");
        log.info("保存用户成功----->{}",user);
        //3、保存用户角色---保存到角色用户关联表
        flag=saveUserRole(userDto,user.getId());
        if (!flag) throw new RuntimeException("保存用户角色中间表出错");
        return flag;
    }

    /**
     * 新增用户角色到关联表
     * @param userDto
     * @param userId
     * @return
     */
    private Boolean saveUserRole(UserDto userDto,Long userId){
        List<UserRole> userRoleList = userDto.getRoleVoIds().stream().map(roleId -> {
            UserRole userRole = UserRole.builder()
                    .userId(userId)   //这个时候用户的id已经生成出来了
                    .roleId(Long.valueOf(roleId))   //角色id
                    .dataState(SuperConstant.DATA_STATE_0)  //数据状态
                    .build();
            return userRole;
        }).collect(Collectors.toList());
        return userRoleService.saveOrUpdateBatch(userRoleList);
    }



    /**
     * 修改用户
     *
     * @param userDto
     * @return
     */
    @Override
    @Transactional
    public boolean updateUser(UserDto userDto) {
        //1、复制属性
        User user = BeanConv.toBean(userDto, User.class);
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("user_id",user.getId());
        //2、删除用户角色
        boolean flag = userRoleService.remove(queryWrapper);
        if (!flag)  throw new RuntimeException("删除用户角色中间表出错");
        //3、修改用户
        flag = this.updateById(user);
        //4、保存用户角色
        flag=saveUserRole(userDto,user.getId());

        return flag;
    }

    /**
     * 删除用户
     * @param id
     * @return
     */
    @Override
    @Transactional  //spring提供的声明式事务，把注解添加到方法上面，
    // java代码中，只要调用了事务方法，就会自动开启事务，方法执行完毕，事务就会自动提交。
    //如果方法执行过程中，有异常，就会回滚事务。
    //但是这种@Transactional 声明式事务有缺点
    public boolean removeUserById(Long id) {
        //1、删除用户角色
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("user_id",id);
        boolean flag = userRoleService.remove(queryWrapper);
        if (!flag)  throw new RuntimeException("删除用户角色中间表出错");
        //2、删除用户
        flag = this.removeById(id);
        return flag;
    }
}

