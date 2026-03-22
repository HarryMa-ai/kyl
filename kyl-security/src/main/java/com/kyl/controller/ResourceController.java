package com.kyl.controller;


import com.kyl.base.ResponseResult;
import com.kyl.dto.ResourceDto;
import com.kyl.entity.Resource;
import com.kyl.service.ResourceService;
import com.kyl.utils.BeanConv;
import com.kyl.utils.EmptyUtil;
import com.kyl.vo.MenuVo;
import com.kyl.vo.ResourceVo;
import com.kyl.vo.TreeVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title ResourceController
 * @description
 * @create 2026/1/27
 */
@RestController
@RequestMapping("/resource")
public class ResourceController {
    @Autowired
    private ResourceService resourceService;


    @GetMapping("/menus")
    public ResponseResult<List<MenuVo>> menus() {
        List<MenuVo> list = resourceService.menus();
        return ResponseResult.success(list);
    }

    @GetMapping("/myButten")
    public ResponseResult<List<MenuVo>> myButten() {
        List<MenuVo> list = resourceService.myButten();
        return ResponseResult.success(list);
    }

    @PostMapping("/list")
    public ResponseResult<List<ResourceVo>> list(@RequestBody ResourceDto resourceDto) {
        List<Resource> resourceList =
                resourceService
                        .lambdaQuery()
                        .eq(!EmptyUtil.isNullOrEmpty(resourceDto.getParentResourceNo()),Resource::getParentResourceNo, resourceDto.getParentResourceNo())
                        .eq(!EmptyUtil.isNullOrEmpty(resourceDto.getResourceType()),Resource::getResourceType, resourceDto.getResourceType())
                        .orderByAsc(Resource::getSortNo)
                        .list();
        List<ResourceVo> list = BeanConv.toBeanList(resourceList, ResourceVo.class);
        return ResponseResult.success(list);
    }

    @PostMapping("/tree")
    public ResponseResult<TreeVo> tree(){
        TreeVo deptListTree = resourceService.findDeptListTree();
        return ResponseResult.success(deptListTree);
    }
}
