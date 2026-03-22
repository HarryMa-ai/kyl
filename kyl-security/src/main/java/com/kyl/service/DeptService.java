package com.kyl.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.kyl.dto.DeptDto;
import com.kyl.entity.Dept;
import com.kyl.vo.DeptVo;
import com.kyl.vo.TreeVo;

import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title DeptService
 * @description
 * @create 2026/1/27
 */
public interface DeptService extends IService<Dept> {
    /**
     * 根据条件查询部门列表
     * @param deptDto
     * @return
     */
    List<DeptVo> findDeptVoListByCondition(DeptDto deptDto);

    /**
     * 组织部门树形结构
     * @return
     */
    TreeVo deptTreeVo();

    /**
     * 新增部门
     * @param deptDto
     * @return
     */
    Boolean saveDept(DeptDto deptDto);

    /**
     * 修改部门
     * @param deptDto
     * @return
     */
    Boolean updateDept(DeptDto deptDto);

    /**
     * 删除部门
     * @param deptNo
     * @return
     */
    Boolean removeDept(String deptNo);

    /**
     * 根据角色Id查询部门列表
     * @param roleIdList
     * @return
     */
    List<DeptVo> findDeptVoListByRoleIds(List<Long> roleIdList);
}
