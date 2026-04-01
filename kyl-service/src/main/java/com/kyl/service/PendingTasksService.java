package com.kyl.service;


import com.kyl.base.PageResponse;
import com.kyl.dto.PendingTasksDto;
import com.kyl.entity.PendingTasks;
import org.activiti.engine.HistoryService;
import org.activiti.engine.history.HistoricTaskInstance;
import org.activiti.engine.history.HistoricTaskInstanceQuery;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author WanJl
 * @version 1.0
 * @title PendingTasksService
 * @description
 * @create 2026/3/29
 */
@Service
public class PendingTasksService {
    /**
     * Activiti7服务的历史记录服务
     */
    @Autowired
    private HistoryService historyService;
    public PageResponse getMyTaskList(PendingTasksDto pendingTasksDto){
        //创建查询条件
        HistoricTaskInstanceQuery taskInstanceQuery = historyService.createHistoricTaskInstanceQuery();//创建历史任务查询
        //判断是否是已处理
        if (ObjectUtils.isNotEmpty(pendingTasksDto.getIsHandle())){
            if (pendingTasksDto.getIsHandle()==1){
                taskInstanceQuery.finished();   //已处理
            }else {
                taskInstanceQuery.unfinished(); //未处理
            }
        }
        //需要一系列的判断来查询
        if (ObjectUtils.isNotEmpty(pendingTasksDto.getAssigneeId())) {
            taskInstanceQuery.taskNameLike("%申请");  //模糊查询
            taskInstanceQuery.taskAssignee(pendingTasksDto.getAssigneeId().toString());//指定处理人
        } else {
            taskInstanceQuery.taskNameLike("%处理");  //模糊查询
            taskInstanceQuery.taskAssignee(pendingTasksDto.getAssigneeId().toString());//指定处理人
        }
        //根据时间范围查询
        if (ObjectUtils.isNotEmpty(pendingTasksDto.getStartTime())&&ObjectUtils.isNotEmpty(pendingTasksDto.getEndTime())){
            taskInstanceQuery   //查询条件
                    .taskCreatedAfter(pendingTasksDto.getStartTime())   //创建时间
                    .taskCompletedBefore(pendingTasksDto.getEndTime()); //完成时间
        }
        //单据类别
        if (ObjectUtils.isNotEmpty(pendingTasksDto.getType())){
            taskInstanceQuery.processVariableValueEquals("processType", pendingTasksDto.getType());
        }
        //单据编号
        if (ObjectUtils.isNotEmpty(pendingTasksDto.getCode())){
            taskInstanceQuery.processVariableValueEquals("processCode", pendingTasksDto.getCode());
        }
        //任务状态
        if (ObjectUtils.isNotEmpty(pendingTasksDto.getStatus())){
            taskInstanceQuery.processVariableValueEquals("processStatus", pendingTasksDto.getStatus());
        }
        //获取总条数
        long total = taskInstanceQuery.count();

        //分页查询
        List<HistoricTaskInstance> taskInstanceList = taskInstanceQuery
                .includeTaskLocalVariables()    //获取任务变量
                .orderByHistoricTaskInstanceStartTime().desc()//按照任务开始时间倒序
                .listPage((pendingTasksDto.getPageNum() - 1 * pendingTasksDto.getPageSize()), //分页
                        pendingTasksDto.getPageSize()   //每页条数
                );

        List<PendingTasks> pendingTasksList =new ArrayList<>();
        for (HistoricTaskInstance taskInstance : taskInstanceList){
            Map<String, Object> processVariables = taskInstance.getTaskLocalVariables();
            PendingTasks pendingTasks = new PendingTasks();
            pendingTasks.setId(taskInstance.getId());
            pendingTasks.setCode(processVariables.get("processCode").toString());//单据编号
            pendingTasks.setType(Integer.parseInt(processVariables.get("processType").toString()));//单据类别
            pendingTasks.setTitle(processVariables.get("processTitle").toString());//任务标题
            pendingTasks.setStatus(Integer.parseInt(processVariables.get("processStatus").toString()));//任务状态
            pendingTasks.setApplicat(processVariables.get("assignee0Name").toString());//申请人
            pendingTasks.setApplicatId(Long.valueOf(taskInstance.getAssignee()));//申请人id
            LocalDateTime applicationTime = LocalDateTime.parse(processVariables.get("applicationTime").toString());
            pendingTasks.setApplicationTime(applicationTime);

            pendingTasksList.add(pendingTasks); //添加进列表
        }


        return PageResponse.of(
                pendingTasksList,   //数据列表
                pendingTasksDto.getPageNum(),//当前页
                pendingTasksDto.getPageSize(),//每页条数
                total//总条数
        );
    }
}