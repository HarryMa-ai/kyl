package com.kyl.controller;


import com.kyl.base.PageResponse;
import com.kyl.base.ResponseResult;
import com.kyl.dto.PendingTasksDto;
import com.kyl.entity.PendingTasks;
import com.kyl.service.PendingTasksService;
import com.kyl.utils.UserThreadLocal;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title PendingTasksController
 * @description 代办
 * @create 2026/3/29
 */
@RestController
@RequestMapping("/pending_tasks/")
@Tag(name = "代办", description = "代办信息管理")
public class PendingTasksController {
    @Autowired
    private PendingTasksService pendingTasksService;
    @PostMapping("/selectByPage")
    @Operation(summary = "查询代办信息", description = "根据条件查询代办信息，传入代办信息对象")
    public ResponseResult<List<PendingTasks>> selectByPage(@RequestBody PendingTasksDto pendingTasksDto){
        //只查询当前的登录人的任务
        Long userId = UserThreadLocal.getMgtUserId();
        pendingTasksDto.setAssigneeId(userId);  //设置当前登录人

        PageResponse pageResponse = pendingTasksService.getMyTaskList(pendingTasksDto);
        return ResponseResult.success(pageResponse);
    }

}
