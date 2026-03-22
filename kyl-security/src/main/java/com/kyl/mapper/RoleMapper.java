package com.kyl.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.github.pagehelper.Page;
import com.kyl.dto.RoleDto;
import com.kyl.entity.Role;
import com.kyl.vo.RoleVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title RoleMapper
 * @description
 * @create 2026/1/26
 */
@Mapper
public interface RoleMapper extends BaseMapper<Role> {
    /**
     * 根据用户Id查询角色列表
     * @param userId
     * @return
     */
    @Select("SELECT role_id FROM sys_user_role WHERE user_id = #{userId}")
    List<Long> findRoleIdsByUserId(Long userId);

    Page<List<RoleVo>> findRoleVoListByUserId(@Param("roleDto") RoleDto roleDto);

}
