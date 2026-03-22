package com.kyl.service;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.kyl.base.PageResponse;
import com.kyl.entity.NursingLevel;
import com.kyl.mapper.NursingLevelMapper;
import com.kyl.utils.BeanConv;
import com.kyl.utils.ObjectUtil;
import com.kyl.vo.NursingLevelVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title NursingLevelService
 * @description
 * @create 2026/2/2
 */
@Service
public class NursingLevelService extends ServiceImpl<NursingLevelMapper, NursingLevel> {
    @Resource
    private UserService userService;
    @Resource
    private NursingPlanService nursingPlanService;
    /**
     * 根据条件分页查询护理等级列表
     * @param pageSize
     * @param pageNum
     * @param name
     * @param status
     * @return
     */
    public PageResponse<NursingLevelVo> listByPage(Integer pageSize, Integer pageNum, String name, Integer status) {
        //1、创建分页对象
        PageHelper.startPage(pageNum, pageSize);
        //2、根据狐狸条件查询护理等级信息，封装成VO对象，根据创建时间倒序排序

        Page<NursingLevel> page = (Page)lambdaQuery().like(ObjectUtil.isNotEmpty(name), NursingLevel::getName, name)  //模糊查询
                .eq(ObjectUtil.isNotEmpty(status), NursingLevel::getStatus, status)   //状态
                .orderByDesc(NursingLevel::getCreateTime)
                .list();

        //5、封装PageResponse对象并返回
        return PageResponse.of(page, NursingLevelVo.class,(n,nVo)->{
            nVo.setCreator(userService.getById(n.getCreateBy()).getRealName());//获取创建人名称
            nVo.setPlanName(nursingPlanService.getById(n.getPlanId()).getPlanName());//获取护理计划名称
        });
    }
}
