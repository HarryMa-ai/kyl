package com.kyl.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kyl.base.PageResponse;
import com.kyl.base.ResponseResult;
import com.kyl.constant.SuperConstant;
import com.kyl.dto.RoleDto;
import com.kyl.entity.Role;
import com.kyl.service.RoleService;
import com.kyl.service.impl.RoleServiceImpl;
import com.kyl.utils.BeanConv;
import com.kyl.vo.RoleVo;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title RoleController
 * @description
 * @create 2026/1/29
 */
@RestController
@RequestMapping("/role")
public class RoleController {
    @Resource
    private RoleService roleService;
    /**
     * 初始化角色列表
     * @return
     */
    @PostMapping("/init-roles")
    public ResponseResult<RoleVo> initRoles(){
        QueryWrapper<Role> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("data_state", SuperConstant.DATA_STATE_0);
        List<Role> list = roleService.list(queryWrapper);
        List<RoleVo> roleVoList = BeanConv.toBeanList(list, RoleVo.class);
        return ResponseResult.success(roleVoList);
    }

    /**
     * 分页查询角色列表
     * @param roleDto 查询参数
     * @param pageNum 当前页码
     * @param pageSize 每页数量
     * @return
     */
    @PostMapping("/page/{pageNum}/{pageSize}")
    public ResponseResult<PageResponse<RoleVo>> page(@RequestBody RoleDto roleDto,
                                                    @PathVariable Integer pageNum,
                                                    @PathVariable Integer pageSize){
        PageResponse<RoleVo> page = roleService.findRolePage(roleDto, pageNum, pageSize);
        return ResponseResult.success(page);
    }

    @PutMapping
    public ResponseResult<Boolean> saveRole(@RequestBody RoleDto roleDto){
        Boolean result = roleService.saveRole(roleDto);
        return ResponseResult.success(result);
    }

    @PatchMapping
    public ResponseResult<Boolean> updateRole(@RequestBody RoleDto roleDto){
        Boolean result = roleService.updateRole(roleDto);
        return ResponseResult.success(result);
    }

    @DeleteMapping("/{roleIds}")
    public ResponseResult<Boolean> deleteRole(@PathVariable Long roleIds){
        Boolean result = roleService.deleteRole(roleIds);
        return ResponseResult.success(result);
    }
}
