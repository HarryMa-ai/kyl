package com.kyl.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kyl.entity.Resource;
import com.kyl.vo.ResourceVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title ResourceMapper
 * @description
 * @create 2026/1/26
 */
@Mapper
public interface ResourceMapper extends BaseMapper<Resource> {
    /**
     * 根据用户Id查询资源列表
     * @param userId
     * @return
     */
    List<ResourceVo> findResourceListByUserId(@Param("userId") Long userId);

    /**
     * 根据角色Id列表查询资源列表
     * @param roleIds
     * @return
     */
    List<ResourceVo> findResourceListByRoleIds(@Param("roleIds")List<Long> roleIds,@Param("resourceType") String resourceType);

    /**
     * 根据角色Id列表查询按钮列表
     * @param roleIds
     * @return
     */
    List<ResourceVo> findButtonListByRoleIds(@Param("roleIds")List<Long> roleIds);

    /**
     * 查询所有资源列表
     * @return
     */
    List<ResourceVo> findResourceList();

}
