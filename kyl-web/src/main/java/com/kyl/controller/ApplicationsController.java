package com.kyl.controller;


import com.kyl.base.PageResponse;
import com.kyl.base.ResponseResult;
import com.kyl.dto.ApplicationsDto;
import com.kyl.dto.PendingTasksDto;
import com.kyl.entity.PendingTasks;
import com.kyl.service.PendingTasksService;
import com.kyl.utils.BeanConv;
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
 * @title ApplicationsController
 * @description
 * @create 2026/3/29
 */

@RestController
@RequestMapping("/applications")
@Tag(name = "申请", description = "申请信息管理")
public class ApplicationsController {
    @Autowired
    private PendingTasksService pendingTasksService;
    @PostMapping("/selectByPage")
    @Operation(summary = "查询申请信息", description = "根据条件查询申请信息，传入申请信息对象")
    public ResponseResult<List<PendingTasks>> selectByPage(@RequestBody ApplicationsDto applicationsDto){
        //只查询当前的登录人的任务
        Long userId = UserThreadLocal.getMgtUserId();
        applicationsDto.setApplicatId(userId);  //设置当前登录人
        //转换对象
        PendingTasksDto bean = BeanConv.toBean(applicationsDto, PendingTasksDto.class);

        PageResponse pageResponse = pendingTasksService.getMyTaskList(bean);
        return ResponseResult.success(pageResponse);
    }
}