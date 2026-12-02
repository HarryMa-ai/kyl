package com.kyl.controller;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.kyl.base.ResponseResult;
import com.kyl.dto.DeptDto;
import com.kyl.entity.Dept;
import com.kyl.service.DeptService;
import com.kyl.vo.DeptVo;
import com.kyl.vo.TreeVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * 部门管理控制器
 *
 * @author WanJl
 * @version 1.0
 * @title DeptController
 * @description 部门的增删改查、树结构、状态修改等核心接口
 * @create 2026/1/27
 */
@Tag(name = "部门管理模块", description = "部门的增删改查、树结构展示、状态修改等接口")
@RestController
@RequestMapping("/dept")
public class DeptController {

    @Resource
    private DeptService deptService;

    /**
     * 条件查询部门列表
     *
     * @param deptDto 部门查询条件DTO（包含部门编号、名称、状态等查询条件）
     * @return 部门VO列表响应结果
     */
    @Operation(summary = "条件查询部门列表", description = "根据部门编号、名称、状态等条件模糊/精准查询部门信息列表，返回封装后的VO数据")
    @PostMapping("/list")
    public ResponseResult<List<DeptVo>> list(@RequestBody DeptDto deptDto) {
        List<DeptVo> list = deptService.findDeptVoListByCondition(deptDto);
        return ResponseResult.success(list);
    }

    /**
     * 获取部门树形结构
     *
     * @return 部门树形结构VO响应结果（一级部门为根节点，包含子部门递归结构）
     */
    @Operation(summary = "获取部门树形结构", description = "查询所有有效部门，组装成树形层级结构，适用于前端下拉树、树形展示场景")
    @PostMapping("/tree")
    public ResponseResult<TreeVo> deptTree() {
        TreeVo treeVo = deptService.deptTreeVo();
        return ResponseResult.success(treeVo);
    }

    /**
     * 新增部门
     *
     * @param deptDto 新增部门参数DTO（包含部门名称、父部门编号、排序、状态等）
     * @return 新增结果（true=成功，false=失败）
     */
    @Operation(summary = "新增部门", description = "添加新的部门信息，支持设置父部门形成层级，需传入部门基本信息")
    @PutMapping
    public ResponseResult<Boolean> createDept(@RequestBody DeptDto deptDto) {
        Boolean flag = deptService.saveDept(deptDto);
        return ResponseResult.success(flag);
    }

    /**
     * 修改部门状态
     *
     * @param deptDto 状态修改参数（必传deptNo部门编号、dataState状态：0=启用，1=禁用）
     * @return 修改结果（true=成功，false=失败）
     */
    @Operation(summary = "修改部门状态", description = "单独修改部门的启用/禁用状态，0表示启用，1表示禁用，需传入部门编号和目标状态")
    @PatchMapping("/is_enable")
    public ResponseResult<Boolean> updateIsEnable(@RequestBody DeptDto deptDto) {
        String dataState = deptDto.getDataState();
        String deptNo = deptDto.getDeptNo();
        //封装修改条件
        UpdateWrapper<Dept> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("dept_no", deptNo);
        updateWrapper.set("data_state", dataState);
        //修改
        Boolean flag = deptService.update(updateWrapper);
        return ResponseResult.success(flag);
    }

    /**
     * 删除部门
     *
     * @param deptNo 路径参数-部门编号
     * @return 删除结果（true=成功，false=失败，包含子部门时一般禁止删除）
     */
    @Operation(summary = "删除部门", description = "根据部门编号删除部门，若部门存在子部门或关联员工，一般会返回删除失败")
    @DeleteMapping("/{deptNo}")
    public ResponseResult<Boolean> deleteDept(
            @Parameter(name = "deptNo", description = "部门编号", required = true, example = "DEPT001")
            @PathVariable String deptNo) {
        Boolean flag = deptService.removeDept(deptNo);
        return ResponseResult.success(flag);
    }

    /**
     * 修改部门信息
     *
     * @param deptDto 部门修改参数DTO（必传deptNo，其他为要修改的信息：名称、父部门、排序等）
     * @return 修改结果（true=成功，false=失败）
     */
    @Operation(summary = "修改部门信息", description = "修改部门的基本信息，支持修改名称、父部门、排序等，需传入部门编号标识修改对象")
    @PatchMapping
    public ResponseResult<Boolean> updateDept(@RequestBody DeptDto deptDto) {
        Boolean flag = deptService.updateDept(deptDto);
        return ResponseResult.success(flag);
    }

}