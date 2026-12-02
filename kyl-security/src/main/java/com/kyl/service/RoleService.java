package com.kyl.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.kyl.base.PageResponse;
import com.kyl.dto.RoleDto;
import com.kyl.entity.Role;
import com.kyl.vo.RoleVo;

import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title RoleService
 * @description
 * @create 2026/1/26
 */
public interface RoleService extends IService<Role> {
    /**
     * 根据用户Id查询角色列表
     * @param userId
     * @return
     */
    List<RoleVo> findRoleVoListByUserId(Long userId);

    /**
     * 分页查询角色列表
     * @param roleDto
     * @param pageNum
     * @param pageSize
     * @return
     */
    PageResponse<RoleVo> findRolePage(RoleDto roleDto, Integer pageNum, Integer pageSize);

    /**
     * 新增角色（含权限分配）
     */
    Boolean saveRole(RoleDto roleDto);

    /**
     * 更新角色（含权限分配）
     */
    Boolean updateRole(RoleDto roleDto);

    /**
     * 删除角色
     */
    Boolean deleteRole(Long roleId);
}
