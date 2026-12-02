package com.kyl.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kyl.constant.DeptCacheConstant;
import com.kyl.constant.SuperConstant;
import com.kyl.dto.DeptDto;
import com.kyl.entity.Dept;
import com.kyl.entity.User;
import com.kyl.exception.BaseException;
import com.kyl.mapper.DeptMapper;
import com.kyl.service.DeptService;
import com.kyl.service.UserService;
import com.kyl.utils.BeanConv;
import com.kyl.utils.EmptyUtil;
import com.kyl.utils.NoProcessing;
import com.kyl.utils.UserThreadLocal;
import com.kyl.vo.DeptVo;
import com.kyl.vo.TreeItemVo;
import com.kyl.vo.TreeVo;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.util.Lists;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author WanJl
 * @version 1.0
 * @title DeptServiceImpl
 * @description
 * @create 2026/1/27
 */
@Service
@Slf4j
public class DeptServiceImpl extends ServiceImpl<DeptMapper, Dept> implements DeptService {
    @Resource
    private DeptMapper deptMapper;

    @Cacheable(value = DeptCacheConstant.LIST, key = "#deptDto.hashCode()")
    @Override
    public List<DeptVo> findDeptVoListByCondition(DeptDto deptDto) {
        // 先去redis数据库里查询，如果redis数据库里没有，则去MySQL数据库里查询

        List<DeptVo> deptVoList = deptMapper.findDeptVoListByCondition(deptDto);
        //查询完后，缓存到redis数据库中
        return deptVoList;
    }

    /**
     * 组织部门树形结构
     *
     * @return
     */
    @Cacheable(value = DeptCacheConstant.TREE)
    @Override
    public TreeVo deptTreeVo() {
        //1、获取根节点
        String parentDeptNo = SuperConstant.ROOT_DEPT_PARENT_ID;    //疗养院节点的父节点

        //2、构建查询条件
        DeptDto param = DeptDto.builder()
                .dataState(SuperConstant.DATA_STATE_0)  //数据状态为0，启用
                .parentDeptNo(NoProcessing.processString(parentDeptNo)) //传入处理后的父部门编号
                .build();
        //3、根据条件查询部门列表
        List<DeptVo> deptVoList = findDeptVoListByCondition(param);
        if (EmptyUtil.isNullOrEmpty(deptVoList)){
            throw new BaseException("部门没有数据");
        }
        //4、获取根节点
        DeptVo rootDept = deptVoList.stream()
                .filter(d -> d.getParentDeptNo().equals(parentDeptNo))
                .collect(Collectors.toList()).get(0);
        //5、返回部门数据
        List<TreeItemVo> treeItemVoList = Lists.newArrayList();

        //6、调用递归获取子节点数据
        recursionTreeItem(treeItemVoList,rootDept,deptVoList);

        return TreeVo.builder().items(treeItemVoList).build();
    }



    /**
     * 递归获取子节点数据
     * @param treeItemVoList 封装返回的数据
     * @param rootDept 当前的部门
     * @param deptVoList 部门列表（全部数据）
     */
    private void recursionTreeItem(List<TreeItemVo> treeItemVoList, DeptVo rootDept, List<DeptVo> deptVoList) {
        //1、构建Item对象
        TreeItemVo treeItemVo = TreeItemVo.builder()
                .id(rootDept.getDeptNo())   //节点Id
                .label(rootDept.getDeptName())   //节点内容
                .build();
        //2、获取当前部门下的所有子部门
        List<DeptVo> childrenList = Lists.newArrayList();
        for (DeptVo deptVo : deptVoList){
            if (deptVo.getParentDeptNo().equals(rootDept.getDeptNo())){
                childrenList.add(deptVo);
            }
        }
        //3、如果子部门不为空，就递归获取子部门数据
        if (!EmptyUtil.isNullOrEmpty(childrenList)){
            List<TreeItemVo> childrenTreeItemVoList = Lists.newArrayList();
            for (DeptVo deptVo : childrenList){
                //递归获取子部门数据
                recursionTreeItem(childrenTreeItemVoList,deptVo,deptVoList);
            }
            //4、设置子部门数据
            treeItemVo.setChildren(childrenTreeItemVoList);
        }
        //5、添加到返回数据中
        treeItemVoList.add(treeItemVo);
    }
    /**
     * 新增部门
     *
     * @param deptDto
     * @return
     */
    @Caching(
            evict = {
                @CacheEvict(value = DeptCacheConstant.TREE,allEntries = true),
                @CacheEvict(value = DeptCacheConstant.LIST,allEntries = true)
            }
    )
    @Override
    public Boolean saveDept(DeptDto deptDto) {
        //1、把DeptDto里面的属性复制到Dpet对象中
        Dept dept = BeanConv.toBean(deptDto, Dept.class);
        dept.setDeptNo(createDeptNo(dept.getParentDeptNo()));//部门编号
        dept.setCreateTime(LocalDateTime.now());    //创建时间
        dept.setUpdateTime(LocalDateTime.now());    //更新时间
        dept.setCreateBy(UserThreadLocal.getMgtUserId());//创建人Id
        dept.setUpdateBy(UserThreadLocal.getMgtUserId());//更新人Id
        log.info("新增的部门为----------->{}",dept);
        return save(dept);
    }

    /**
     * 创建部门编号
     * @param parentDeptNo
     * @return
     */
    private String createDeptNo(String parentDeptNo){
        //1、部门层级不能超过4级
        if (NoProcessing.processString(parentDeptNo).length()/3==5){
            throw new BaseException("部门层级不能超过4级");
        }

        //2、构建部门编号，有两种情况
        //有子部门，就在已有子部门的基础上累加
        //没有子部门，直接新增子部门编号
        DeptDto deptDto = DeptDto.builder()
                .parentDeptNo(parentDeptNo) //父部门编号
                .build();
        //根据部门编号查询子部门列表
        List<DeptVo> deptVoList = deptMapper.findDeptVoListByCondition(deptDto);

        //没有下属部门的情况
        if (EmptyUtil.isNullOrEmpty(deptVoList)){
            return NoProcessing.createNo(parentDeptNo,false);
        }else {//有下属部门的情况
            //获取下属部门中最大的部门编号
            Long deptNo = deptVoList.stream().map(dept -> Long.valueOf(dept.getDeptNo())).max(Comparator.comparing(i -> i)).get();
            return NoProcessing.createNo(String.valueOf(deptNo),true);
        }

    }

    /**
     * 修改部门
     *
     * @param deptDto
     * @return
     */
    @Caching(evict = {
            @CacheEvict(value = DeptCacheConstant.TREE,allEntries = true),
            @CacheEvict(value = DeptCacheConstant.LIST,allEntries = true),
    })
    @Override
    public Boolean updateDept(DeptDto deptDto) {
        Dept dept = BeanConv.toBean(deptDto, Dept.class);
        dept.setUpdateBy(UserThreadLocal.getMgtUserId());   //更新人Id
        dept.setUpdateTime(LocalDateTime.now());    //更新时间
        return updateById(dept);
    }

    /**
     * 删除部门
     *
     * @param deptNo
     * @return
     */
    @Caching(evict = {
            @CacheEvict(value = DeptCacheConstant.TREE,allEntries = true),
            @CacheEvict(value = DeptCacheConstant.LIST,allEntries = true)
    })
    @Override
    public Boolean removeDept(String deptNo) {
        UpdateWrapper updateWrapper=new UpdateWrapper<>();
        updateWrapper.eq("dept_no",deptNo);
        return this.remove(updateWrapper);
    }

    /**
     * 根据角色Id查询部门列表
     *
     * @param roleIdList
     * @return
     */
    @Override
    public List<DeptVo> findDeptVoListByRoleIds(List<Long> roleIdList) {
        return deptMapper.findDeptVoListByRoleIds(roleIdList);
    }
}
