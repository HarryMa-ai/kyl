package com.kyl.dto;

import lombok.Data;

@Data
public class CheckInFlowDTO {

    /**
     * 处理人ID
     */
    private String assigneeId;

    /**
     * 入住编码
     */
    private String code;

    /**
     * 流程状态
     */
    private Integer flowStatus;

    /**
     * 任务Id
     */
    private String taskId;
}