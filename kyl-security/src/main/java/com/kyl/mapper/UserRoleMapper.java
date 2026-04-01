package com.kyl.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kyl.entity.UserRole;
import com.kyl.vo.UserRoleVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title UserRoleMapper
 * @description
 * @create 2026/1/29
 */
@Mapper
public interface UserRoleMapper extends BaseMapper<UserRole> {
    List<UserRoleVO> selectByUserIdAfter(Long userId);

}
