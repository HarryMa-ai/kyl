package com.kyl.service;


import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kyl.entity.AccreditationRecord;
import com.kyl.entity.Task;
import com.kyl.mapper.ActFlowCommMapper;
import com.kyl.mapper.TaskMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 流程公共服务（纯 MP 写法，无 impl）
 */
@Service
public class ActFlowCommService extends ServiceImpl<TaskMapper, Task>{
    @Autowired
    private ActFlowCommMapper actFlowCommMapper;

    /**
     * 判断当前用户是否为当前步骤处理人，返回展示标识
     * @param taskId 任务ID
     * @param flowStatus 传入流程状态
     * @param dbFlowStatus 数据库流程状态
     * @return 0=只看记录  1=展示详情
     */
    public int isCurrentUserAndStep(String taskId, Integer flowStatus, Integer dbFlowStatus) {
        // 1. 任务ID无效 → 只看记录
        if (taskId == null) {
            return 0;
        }

        // 2. 流程状态不一致 → 不是当前步骤 → 只看记录
        if (!flowStatus.equals(dbFlowStatus)) {
            return 0;
        }

        // 3. MP 查询当前任务是否存在 & 状态匹配
        Task task = this.getOne(Wrappers.<Task>lambdaQuery()
                .eq(Task::getId, taskId)
                .eq(Task::getFlowStatus, dbFlowStatus)
                .last("LIMIT 1"));

        // 4. 任务存在 = 当前步骤 → 展示详情
        return task != null ? 1 : 0;
    }

    public List<AccreditationRecord> findApprovalRecords(Long businessId, Integer taskType) {
        return actFlowCommMapper.findApprovalRecords(businessId, taskType);
    }
}