package com.kyl.service.impl;


import com.kyl.service.LoginService;
import com.kyl.service.UserService;
import com.kyl.vo.UserAuth;
import com.kyl.vo.UserVo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;

/**
 * @author WanJl
 * @version 1.0
 * @title UserDetailsServiceImpl
 * @description 用户登录服务
 * @create 2026/1/23
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Resource
    UserService userService;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        //这里我们默认使用账号和密码进行登录，如果是多种方式登录，可以使用重载
        UserVo userVo = userService.findUserVoForLogin(username);
        //让SpringSecurity去验证用户名和密码
        return new UserAuth(userVo);
    }
}
