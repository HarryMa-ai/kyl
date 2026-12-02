package com.kyl.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kyl.constant.SuperConstant;
import com.kyl.entity.Resource;
import com.kyl.exception.BaseException;
import com.kyl.mapper.ResourceMapper;
import com.kyl.mapper.RoleMapper;
import com.kyl.service.ResourceService;
import com.kyl.service.RoleService;
import com.kyl.utils.BeanConv;
import com.kyl.utils.EmptyUtil;
import com.kyl.utils.NoProcessing;
import com.kyl.utils.UserThreadLocal;
import com.kyl.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.util.Lists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.kyl.constant.SuperConstant.DATA_STATE_0;

/**
 * @author WanJl
 * @version 1.0
 * @title ResourceServiceImpl
 * @description
 * @create 2026/1/26
 */
@Service
@Slf4j
public class ResourceServiceImpl extends ServiceImpl<ResourceMapper, Resource> implements ResourceService {

    @Autowired
    private ResourceMapper resourceMapper;
    @Autowired
    private RoleMapper roleMapper;
    @Override
    public List<ResourceVo> findResourceListByUserId(Long userId) {

        return resourceMapper.findResourceListByUserId(userId);
    }

    @Override
    public List<MenuVo> menus() {
        //1、获取当前登录的用户的Id
        Long mgtUserId = UserThreadLocal.getMgtUserId();
        log.info("当前登录的用户的Id为------------->{}", mgtUserId);
        //2、根据用户Id查询角色
        List<Long> roleIds = roleMapper.findRoleIdsByUserId(mgtUserId);
        if (CollUtil.isEmpty(roleIds)){
            throw new BaseException("用户没有角色，请为用户分配角色和菜单");
        }
        //3、根据角色Id列表查询权限列表
        List<ResourceVo> resourceVoList = resourceMapper.findResourceListByRoleIds(roleIds,"m");

        List<MenuVo> list =new ArrayList<>();
        //4、递归封装菜单
        recursionMenuVo(list,resourceVoList);
        return list;
    }


    /**
     * 自定义的递归封装菜单的方法
     * @param list 菜单列表
     * @param resourceVoList 资源列表
     * @return
     */
    private List<MenuVo> recursionMenuVo(List<MenuVo> list, List<ResourceVo> resourceVoList) {
        for (ResourceVo resourceVo : resourceVoList){
            //判断当前的资源的父节点id是否为指定父节点id，是否为目录
            if (resourceVo.getParentResourceNo().equals(SuperConstant.ROOT_PARENT_ID)){
                MenuVo menuVo = new MenuVo();
                menuVo.setName(resourceVo.getResourceName());
                menuVo.setPath("/"+resourceVo.getRequestPath());
                menuVo.setComponent(SuperConstant.COMPONENT_LAYOUT);
                //封装资源的meta属性对象
                MenuMetaVo menuMetaVo = MenuMetaVo.builder()
                        .title(resourceVo.getResourceName())
                        .icon(resourceVo.getIcon())
                        .build();
                menuVo.setMeta(menuMetaVo);
                menuVo.setResourceType(resourceVo.getResourceType());
                menuVo.setRedirect("/"+resourceVo.getResourceName());
                menuVo.setChildren(getChildrenList(resourceVo,resourceVoList,resourceVo.getRequestPath()));  //获取子菜单
                list.add(menuVo);
            }
        }
        return list;
    }

    /**
     * 递归获取菜单的子菜单
     * @param resourceVo 资源对象
     * @param resourceVoList 资源列表
     * @param requestPath   请求路径
     * @return
     */
    private List<MenuVo> getChildrenList(ResourceVo resourceVo, List<ResourceVo> resourceVoList, String requestPath) {
        //1、获取当前资源下的所有子资源
        ArrayList<MenuVo> childrenList = Lists.newArrayList();
        //2、循环遍历获取子资源
        for (ResourceVo resource : resourceVoList){
            //判断子菜单的父节点id有没有和resourceVo的id相等的
            if (resource.getParentResourceNo().equals(resourceVo.getResourceNo())){
                MenuVo menuVo= new MenuVo();
                menuVo.setName(resource.getResourceName());
                menuVo.setPath(resource.getRequestPath());  //封装请求路径
                menuVo.setComponent(requestPath+"/"+resource.getRequestPath()); //封装完整请求路径
                menuVo.setResourceType(resource.getResourceType());
                MenuMetaVo menuMetaVo = MenuMetaVo.builder()    //封装meta属性对象
                        .title(resource.getResourceName())
                        .icon(resource.getIcon())
                        .build();
                menuVo.setMeta(menuMetaVo);
                menuVo.setRedirect("/"+resourceVo.getResourceName()+"/"+resource.getResourceName());
                //递归获取子菜单
                menuVo.setChildren(getChildrenList(resource,resourceVoList,resourceVo.getRequestPath()));
                childrenList.add(menuVo);
            }
        }
        return childrenList;
    }

    /**
     * 自定义的递归封装按钮的方法
     * @return
     */
    @Override
    public List<MenuVo> myButten() {
        //1、获取当前登录的用户的Id
        Long mgtUserId = UserThreadLocal.getMgtUserId();
        //2、根据用户Id查询角色
        List<Long> roleIds = roleMapper.findRoleIdsByUserId(mgtUserId);
        if (CollUtil.isEmpty(roleIds)){
            throw new BaseException("用户没有角色，请为用户分配角色和菜单");
        }
        //3、根据角色Id列表查询权限列表
        List<ResourceVo> resourceVoList = resourceMapper.findButtonListByRoleIds(roleIds);
        log.info("myButten---权限列表为------------->{}", resourceVoList);
        List<MenuVo> list =new ArrayList<>();
        //4、递归封装按钮
        recursionButtonVo(list,resourceVoList);
        log.info("myButten---封装的按钮列表为------------->{}", list);
        return list;
    }

    /**
     * 封装按钮
     * @param list
     * @param resourceVoList
     * @return
     */
    private List<MenuVo> recursionButtonVo(List<MenuVo> list, List<ResourceVo> resourceVoList) {
        for (ResourceVo resourceVo : resourceVoList){
            if (resourceVo.getParentResourceNo().equals(SuperConstant.ROOT_PARENT_ID)){
                MenuVo menuVo = new MenuVo();
                menuVo.setName(resourceVo.getResourceName());
                menuVo.setPath(resourceVo.getRequestPath());
                menuVo.setChildren(getAllChildrens(resourceVo,resourceVoList));
                list.add(menuVo);
            }
        }
        return list;
    }

    /**
     * 获取所有子菜单
     * @param resourceVo
     * @param resourceVoList
     * @return
     */
    private List<MenuVo> getAllChildrens(ResourceVo resourceVo, List<ResourceVo> resourceVoList) {
        //1、新建一个集合
        ArrayList<MenuVo> childrenList = Lists.newArrayList();
        //2、循环遍历
        for (ResourceVo resource : resourceVoList){
            //判断子菜单的父节点id有没有和resourceVo的id相等的
            if (resource.getParentResourceNo().equals(resourceVo.getResourceNo())){
                MenuVo menuVo = new MenuVo();
                menuVo.setName(resource.getResourceName());
                menuVo.setPath(resource.getRequestPath());
                menuVo.setChildren(getAllChildrens(resource,resourceVoList));
                childrenList.add(menuVo);
            }
        }
        return childrenList;
    }

    @Override
    public List<ResourceVo> findResourceListByRoleIds(List<Long> id) {
        return resourceMapper.findResourceListByRoleIds(id,null);
    }


    @Override
    public TreeVo findDeptListTree() {
        List<TreeItemVo> rootNodes = new ArrayList<>();
        try {
            // 1. 查询所有部门数据
            List<ResourceVo> allResource = resourceMapper.findResourceList();
            if (allResource == null || allResource.isEmpty()) {
                log.info("无部门数据，返回空树形结构");
                return new TreeVo(rootNodes);
            }

            // 2. 构建ID -> TreeItemVo的映射（用数据库的id字段作为唯一标识，避免业务编号重复/缺失）
            Map<String, TreeItemVo> treeItemMap = new HashMap<>();

            // 第一步：转换所有部门为TreeItemVo，全量非空校验
            for (ResourceVo resourceVo : allResource) {
                // 核心：用数据库的id作为节点唯一ID（日志中Row有id字段，非空）
                String nodeId = resourceVo.getResourceNo() == null ? "" : resourceVo.getResourceNo().toString();
                // 部门名称为空时默认显示"未命名部门"
                String nodeLabel = resourceVo.getResourceName() == null ? "未命名部门" : resourceVo.getResourceName();
                // 父部门编号（转成String，统一格式）
                String parentDeptNo = resourceVo.getParentResourceNo() == null ? "" : resourceVo.getParentResourceNo().toString();

                // 构建TreeItemVo（用Builder，children默认初始化）
                TreeItemVo treeItem = TreeItemVo.builder()
                        .id(nodeId)
                        .label(nodeLabel)
                        .children(new ArrayList<>())
                        .build();
                // 存入Map（key为节点ID，非空）
                treeItemMap.put(nodeId, treeItem);

                log.debug("转换部门：ID={}, 名称={}, 父编号={}", nodeId, nodeLabel, parentDeptNo);
            }

            // 第二步：绑定父子关系 + 筛选根节点（全量非空校验）
            for (ResourceVo resourceVo : allResource) {
                // 基础字段非空处理
                String nodeId = resourceVo.getResourceNo() == null ? "" : resourceVo.getResourceNo().toString();
                String parentDeptNo = resourceVo.getParentResourceNo() == null ? "" : resourceVo.getParentResourceNo().toString();

                // 1. 获取当前节点（非空校验）
                TreeItemVo currentItem = treeItemMap.get(nodeId);
                if (currentItem == null) {
                    log.warn("部门ID={}转换的TreeItemVo为空，跳过绑定", nodeId);
                    continue;
                }

                // 2. 判断根节点：父编号为空/0/空字符串 → 根节点
                if (parentDeptNo.isEmpty() || DATA_STATE_0.equals(parentDeptNo)) {
                    rootNodes.add(currentItem);
                    continue;
                }

                // 3. 绑定子节点到父节点（父节点非空校验）
                TreeItemVo parentItem = treeItemMap.get(parentDeptNo);
                if (parentItem == null) {
                    log.warn("部门ID={}的父部门ID={}不存在，设为根节点", nodeId, parentDeptNo);
                    rootNodes.add(currentItem);
                    continue;
                }
                if(parentItem.getChildren() == null) {
                    //log.warn("parentItem.getChildren(): {}", parentItem.getChildren());
                    //'parentItem.getChildren()' 的结果总是 'null'
                }
                parentItem.getChildren().add(currentItem);
            }

        } catch (Exception e) {
            log.error("构建部门树形结构失败", e);
            // 异常时返回空树形，避免接口500
            return new TreeVo(new ArrayList<>());
        }

        // 4. 返回封装后的TreeVo
        return new TreeVo(rootNodes);
    }

    @Override
    public Boolean saveResource(ResourceVo resourceVo) {
        Resource resource = BeanConv.toBean(resourceVo, Resource.class);
        resource.setResourceNo(createResourceNo(resource.getParentResourceNo()));
        resource.setCreateTime(LocalDateTime.now());
        resource.setUpdateTime(LocalDateTime.now());
        resource.setCreateBy(UserThreadLocal.getMgtUserId());
        resource.setUpdateBy(UserThreadLocal.getMgtUserId());
        resource.setDataState(SuperConstant.DATA_STATE_0);
        return save(resource);
    }

    private String createResourceNo(String parentResourceNo) {
        if (EmptyUtil.isNullOrEmpty(parentResourceNo)) {
            parentResourceNo = SuperConstant.ROOT_PARENT_ID;
        }
        if (NoProcessing.processString(parentResourceNo).length() / 3 == 5) {
            throw new BaseException("资源层级不能超过4级");
        }
        List<ResourceVo> children = resourceMapper.findResourceList();
        List<ResourceVo> siblingList = new ArrayList<>();
        for (ResourceVo vo : children) {
            if (parentResourceNo.equals(vo.getParentResourceNo())) {
                siblingList.add(vo);
            }
        }
        if (EmptyUtil.isNullOrEmpty(siblingList)) {
            return NoProcessing.createNo(parentResourceNo, false);
        } else {
            Long maxNo = siblingList.stream()
                    .map(vo -> Long.valueOf(vo.getResourceNo()))
                    .max(Comparator.comparing(i -> i)).get();
            return NoProcessing.createNo(String.valueOf(maxNo), true);
        }
    }

    @Override
    public Boolean updateResource(ResourceVo resourceVo) {
        Resource resource = BeanConv.toBean(resourceVo, Resource.class);
        resource.setUpdateBy(UserThreadLocal.getMgtUserId());
        resource.setUpdateTime(LocalDateTime.now());
        UpdateWrapper<Resource> wrapper = new UpdateWrapper<>();
        wrapper.eq("resource_no", resourceVo.getResourceNo());
        return update(resource, wrapper);
    }

    @Override
    public Boolean deleteResource(String resourceNo) {
        UpdateWrapper<Resource> wrapper = new UpdateWrapper<>();
        wrapper.eq("resource_no", resourceNo);
        wrapper.set("data_state", SuperConstant.DATA_STATE_1);
        return update(wrapper);
    }

    @Override
    public Boolean updateResourceState(String resourceNo, String dataState) {
        UpdateWrapper<Resource> wrapper = new UpdateWrapper<>();
        wrapper.eq("resource_no", resourceNo);
        wrapper.set("data_state", dataState);
        return update(wrapper);
    }


}
