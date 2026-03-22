package com.kyl.controller;

import com.kyl.base.ResponseResult;
import com.kyl.dto.LoginDto;
import com.kyl.service.LoginService;
import com.kyl.vo.UserVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 登录控制器
 * 提供用户登录相关的API接口
 */
@Api(tags = "登录管理", description = "用户登录相关操作")
@RestController
@RequestMapping("/security")
public class LoginController {

    @Autowired
    private LoginService loginService;

    /**
     * 用户登录接口
     * 接收用户名密码等登录信息，返回登录结果
     *
     * @param loginDto 登录数据传输对象，包含用户名、密码等信息
     * @return ResponseResult<UserVo> 统一响应结果，包含用户信息
     */
    @ApiOperation(value = "用户登录", notes = "根据用户名密码进行登录验证")
    @PostMapping("/login")
    public ResponseResult<UserVo> login(@ApiParam(value = "登录信息", required = true)
                                        @RequestBody LoginDto loginDto) {
        // 调用LoginService的login方法，传入loginDto参数
        UserVo userVo = loginService.login(loginDto);
        // 响应给前端
        return ResponseResult.success(userVo);
    }
}
