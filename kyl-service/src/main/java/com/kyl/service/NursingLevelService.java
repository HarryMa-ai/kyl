package com.kyl.service;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.kyl.base.PageResponse;
import com.kyl.entity.NursingLevel;
import com.kyl.entity.NursingPlan;
import com.kyl.entity.User;
import com.kyl.mapper.NursingLevelMapper;
import com.kyl.utils.BeanConv;
import com.kyl.utils.ObjectUtil;
import com.kyl.vo.NursingLevelVo;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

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
        PageHelper.startPage(pageNum, pageSize);

        Page<NursingLevel> page = (Page)lambdaQuery().like(ObjectUtil.isNotEmpty(name), NursingLevel::getName, name)
                .eq(ObjectUtil.isNotEmpty(status), NursingLevel::getStatus, status)
                .orderByDesc(NursingLevel::getCreateTime)
                .list();

        // 批量加载创建人和护理计划名称，避免 N+1 查询
        List<NursingLevel> records = page.getResult();
        Set<Long> userIds = records.stream().map(NursingLevel::getCreateBy).collect(Collectors.toSet());
        Set<Long> planIds = records.stream().map(NursingLevel::getPlanId).collect(Collectors.toSet());

        Map<Long, String> userNameMap = userService.listByIds(userIds).stream()
                .collect(Collectors.toMap(User::getId, User::getRealName));
        Map<Long, String> planNameMap = nursingPlanService.listByIds(planIds).stream()
                .collect(Collectors.toMap(NursingPlan::getId, NursingPlan::getPlanName));

        return PageResponse.of(page, NursingLevelVo.class, (n, nVo) -> {
            nVo.setCreator(userNameMap.get(n.getCreateBy()));
            nVo.setPlanName(planNameMap.get(n.getPlanId()));
        });
    }
}
