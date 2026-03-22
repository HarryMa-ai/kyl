package com.kyl.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kyl.dto.DeptDto;
import com.kyl.entity.Dept;
import com.kyl.vo.DeptVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title DeptMapper
 * @description
 * @create 2026/1/27
 */
@Mapper
public interface DeptMapper extends BaseMapper<Dept> {
    /**
     * 根据条件查询部门列表
     * @param deptDto
     * @return
     */
    List<DeptVo> findDeptVoListByCondition(@Param("deptDto") DeptDto deptDto);

    /**
     * 根据角色Id查询部门列表
     * @param roleIdList
     * @return
     */
    List<DeptVo> findDeptVoListByRoleIds(@Param("roleIdList") List<Long> roleIdList);
}
