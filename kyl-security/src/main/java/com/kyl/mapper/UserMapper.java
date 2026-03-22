package com.kyl.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.github.pagehelper.Page;
import com.kyl.base.PageResponse;
import com.kyl.dto.UserDto;
import com.kyl.entity.User;
import com.kyl.vo.UserVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title UserMapper
 * @description
 * @create 2026/1/26
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
    /**
     * 分页查询用户列表
     *
     * @param userDto
     * @return
     */
    Page<List<UserVo>> selectPageList(@Param("userDto") UserDto userDto);
}
