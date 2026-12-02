package com.kyl.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.kyl.entity.Resource;
import com.kyl.vo.MenuVo;
import com.kyl.vo.ResourceVo;
import com.kyl.vo.TreeVo;

import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title ResourceService
 * @description
 * @create 2026/1/26
 */
public interface ResourceService extends IService<Resource> {
    /**
     * 根据用户Id查询资源列表
     * @param userId
     * @return
     */
    List<ResourceVo> findResourceListByUserId(Long userId);

    /**
     * 查询菜单列表
     * 查询当前登陆人角色的动态菜单
     * @return
     */
    List<MenuVo> menus();

    /**
     * 查询按钮列表
     * @return
     */
    List<MenuVo> myButten();

    /**
     * 根据角色Id列表查询资源列表
     * @param id
     * @return
     */
    List<ResourceVo> findResourceListByRoleIds(List<Long> id);

    /**
     * 查询部门列表树
     * @return
     */
    TreeVo findDeptListTree();

    /**
     * 新增资源
     */
    Boolean saveResource(ResourceVo resourceVo);

    /**
     * 修改资源
     */
    Boolean updateResource(ResourceVo resourceVo);

    /**
     * 删除资源（软删除）
     */
    Boolean deleteResource(String resourceNo);

    /**
     * 启用/禁用资源
     */
    Boolean updateResourceState(String resourceNo, String dataState);
}
