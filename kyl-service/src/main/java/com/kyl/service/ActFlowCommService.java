package com.kyl.service;


import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kyl.entity.AccreditationRecord;
import com.kyl.entity.Task;
import com.kyl.mapper.ActFlowCommMapper;
import com.kyl.mapper.TaskMapper;
import org.activiti.engine.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 流程公共服务（纯 MP 写法，无 impl）
 */
@Service
public class ActFlowCommService extends ServiceImpl<TaskMapper, Task>{
    @Autowired
    private ActFlowCommMapper actFlowCommMapper;
    @Autowired
    private TaskService taskService;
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
    public void completeProcess(String taskId,
                                String assigneeId,
                                Integer result,
                                String comment,
                                Map<String, Object> variables) {
        // 1. 查询任务是否存在
        org.activiti.engine.task.Task task = taskService.createTaskQuery()
                .taskId(taskId)
                .singleResult();

        if (task == null) {
            throw new RuntimeException("任务不存在：" + taskId);
        }

        // 2. 校验是否是当前处理人（可选）
        if (!assigneeId.equals(task.getAssignee())) {
            throw new RuntimeException("当前用户不是该任务的处理人");
        }

        // 3. 设置流程变量
        if (variables == null) {
            variables = new HashMap<>();
        }
        variables.put("auditStatus", result); // 使用传入的result作为审核状态
        variables.put("approver", assigneeId); // 使用传入的assigneeId作为审批人
        variables.put("comment", comment); // 添加审批意见

        // 4. 完成任务
        taskService.complete(taskId, variables);
    }

    /**
     * 获取下一步任务的处理人ID
     * @param processKey 流程定义键
     * @param businessKey 业务标识（格式：流程定义键:业务ID）
     * @return 下一步任务的处理人ID，如果没有找到则返回null
     */
    public Long getNextAssignee(String processKey, String businessKey) {
        // 1. 查询当前任务
        org.activiti.engine.task.Task currentTask = taskService.createTaskQuery()
                .processDefinitionKey(processKey)
                .processInstanceBusinessKey(businessKey)
                .singleResult();

        if (currentTask == null) {
            return null;
        }

        // 2. 完成任务以推进流程
        taskService.complete(currentTask.getId());

        // 3. 查询下一步任务
        org.activiti.engine.task.Task nextTask = taskService.createTaskQuery()
                .processDefinitionKey(processKey)
                .processInstanceBusinessKey(businessKey)
                .singleResult();

        if (nextTask == null) {
            return null;
        }

        // 4. 返回下一步任务的处理人ID
        return Long.parseLong(nextTask.getAssignee());
    }

}