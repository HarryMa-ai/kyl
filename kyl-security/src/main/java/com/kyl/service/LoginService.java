package com.kyl.service;


import com.kyl.dto.LoginDto;
import com.kyl.vo.UserVo;

/**
 * @author WanJl
 * @version 1.0
 * @title LoginService
 * @description 登录服务接口
 * @create 2026/1/23
 */
public interface LoginService {
    /**
     * 用户登录
     * @param loginDto 登录参数
     * @return
     */
    UserVo login(LoginDto loginDto);
}
