package com.kyl.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.kyl.base.PageResponse;
import com.kyl.dto.UserDto;
import com.kyl.entity.User;
import com.kyl.vo.UserVo;

/**
 * @author WanJl
 * @version 1.0
 * @title UserService
 * @description 用户服务
 * @create 2026/1/23
 */
public interface UserService extends IService<User> {
    /**
     * 登录用的根据用户名查询用户VO对象
     * @param username
     * @return
     */
    UserVo findUserVoForLogin(String username);

    /**
     * 分页查询用户列表
     * @param userDto 查询条件
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 用户列表
     */
    PageResponse<UserVo> findUserPage(UserDto userDto, Integer pageNum, Integer pageSize);

    /**
     * 保存用户
     * @param userDto
     * @return
     */
    boolean saveUser(UserDto userDto);

    /**
     * 修改用户
     * @param userDto
     * @return
     */
    boolean updateUser(UserDto userDto);

    /**
     * 删除用户
     * @param id
     * @return
     */
    boolean removeUserById(Long id);
}
