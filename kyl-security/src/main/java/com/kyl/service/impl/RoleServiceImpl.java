package com.kyl.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.kyl.base.PageResponse;
import com.kyl.dto.RoleDto;
import com.kyl.entity.Role;
import com.kyl.mapper.RoleMapper;
import com.kyl.service.DeptService;
import com.kyl.service.ResourceService;
import com.kyl.service.RoleService;
import com.kyl.utils.EmptyUtil;
import com.kyl.vo.DeptVo;
import com.kyl.vo.ResourceVo;
import com.kyl.vo.RoleVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author WanJl
 * @version 1.0
 * @title RoleServiceImpl
 * @description
 * @create 2026/1/26
 */
@Service
@Slf4j
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {

    @Resource
    private RoleMapper roleMapper;
    @Resource
    private ResourceService resourceService;
    @Resource
    private DeptService deptService;

    @Override
    public List<RoleVo> findRoleVoListByUserId(Long userId) {
        //根据userId查询角色Id
        List<Long> roleIdList = roleMapper.findRoleIdsByUserId(userId);
        //根据角色Id查询角色列表
        List<Role> roleList = this.listByIds(roleIdList);
        //封装VO
        List<RoleVo> roleVoList = new ArrayList<>();
        for (Role role : roleList) {
            roleVoList.add(BeanUtil.toBean(role, RoleVo.class));
        }
        log.info("RoleServiceImpl查询用户角色列表成功----->{}", roleVoList);
        return roleVoList;
    }

    /**
     * 分页查询角色列表
     *
     * @param roleDto
     * @param pageNum
     * @param pageSize
     * @return
     */
    @Override
    public PageResponse<RoleVo> findRolePage(RoleDto roleDto, Integer pageNum, Integer pageSize) {
        //1、开启分页
        PageHelper.startPage(pageNum, pageSize);
        //2、查询分页数据
        Page<List<RoleVo>> page = roleMapper.findRoleVoListByUserId(roleDto);

        //3、封装数据
        PageResponse<RoleVo> roleVoPageResponse = PageResponse.of(page, RoleVo.class);

        List<Long> roleIdList = roleVoPageResponse.getRecords().stream().map(RoleVo::getId).collect(Collectors.toList());


        if (!EmptyUtil.isNullOrEmpty(roleVoPageResponse.getRecords())) {
            //4、装配对于的资源数据权限
            List<ResourceVo> resourceVoList = resourceService.findResourceListByRoleIds(roleIdList);
            //5、装配当前的部门数据权限
            List<DeptVo> deptVoList = deptService.findDeptVoListByRoleIds(roleIdList);
            roleVoPageResponse.getRecords().forEach(roleVo -> {
                //创建一个资源集合
                Set<String> resourceNoSet = resourceVoList.stream()
                        //资源的角色id如果和当前角色id一致
                        .filter(resourceVo -> resourceVo.getRoleId().equals(String.valueOf(roleVo.getId())))
                        .map(ResourceVo::getResourceNo).collect(Collectors.toSet());
                String[] resourceNoSetArray = resourceNoSet.toArray(new String[0]);
                log.info("资源编号集合------->{}", Arrays.toString(resourceNoSetArray));
                roleVo.setCheckedResourceNos(resourceNoSetArray);

                //装配部门数据权限
                Set<String> deptNoSet = deptVoList.stream()
                        .filter(deptVo -> deptVo.getRoleId().equals(String.valueOf(roleVo.getId())))
                        .map(DeptVo::getDeptNo).collect(Collectors.toSet());
                roleVo.setCheckedDeptNos(deptNoSet.toArray(new String[0]));
            });
            log.info("资源列表---->{}", resourceVoList);
        }

        return roleVoPageResponse;
    }
}
