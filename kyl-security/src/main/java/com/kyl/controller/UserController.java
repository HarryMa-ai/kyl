package com.kyl.controller;


import com.alibaba.fastjson.JSONObject;
import com.kyl.base.PageResponse;
import com.kyl.base.ResponseResult;
import com.kyl.dto.UserDto;
import com.kyl.entity.User;
import com.kyl.service.UserService;
import com.kyl.utils.BeanConv;
import com.kyl.utils.UserThreadLocal;
import com.kyl.vo.UserVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title UserController
 * @description
 * @create 2026/1/27
 */
@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserService userService;

    @GetMapping("/current-user")
    public ResponseResult<UserVo> findCurrentUser(){
        //从当前线程中获取用户信息
        String subject = UserThreadLocal.getSubject();
        //转换成UserVo对象
        UserVo userVo = JSONObject.parseObject(subject, UserVo.class);
        log.info("当前用户信息为---------->{}",userVo);
        return ResponseResult.success(userVo);
    }

    /**
     * 查询用户列表
     * @return
     */
    @PostMapping("/list")
    public ResponseResult<List<UserVo>> findUserList(){
        List<User> list = userService.list();
        List<UserVo> userVoList = BeanConv.toBeanList(list, UserVo.class);
        return ResponseResult.success(userVoList);
    }

    /**
     * 分页查询用户列表
     * @param userDto 查询参数
     * @param pageNum 当前页码
     * @param pageSize 每页显示数量
     * @return
     */
    @PostMapping("/page/{pageNum}/{pageSize}")
    public ResponseResult<PageResponse<UserVo>> findUserPageList(@RequestBody UserDto userDto,
                                                                    @PathVariable("pageNum") Integer pageNum,
                                                                    @PathVariable("pageSize") Integer pageSize){
        PageResponse<UserVo> pageResponse=userService.findUserPage(userDto, pageNum, pageSize);
        return ResponseResult.success(pageResponse);
    }

    /**
     * 保存用户
     * @param userDto
     * @return
     */
    @PutMapping
    public ResponseResult<Boolean> saveUser(@RequestBody UserDto userDto){
        boolean flag = userService.saveUser(userDto);
        return ResponseResult.success(flag);
    }

    /**
     * 修改用户
     * @param userDto
     * @return
     */
    @PatchMapping
    public ResponseResult<Boolean> updateUser(@RequestBody UserDto userDto){
        log.info("修改用户信息---------->{}",userDto);
        boolean flag = userService.updateUser(userDto);
        return ResponseResult.success(flag);
    }

    @DeleteMapping("/remove/{id}")
    public ResponseResult<Boolean> removeUser(@PathVariable("id") Long id){
        log.info("删除用户---------->{}",id);
        boolean flag = userService.removeUserById(id);
        return ResponseResult.success(flag);
    }


}
