package com.kyl.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class Task {
    @TableId(type = IdType.AUTO)
    private Long id;          // 任务ID
    private Integer flowStatus; // 流程状态
    // 你可以加其他字段，不影响当前逻辑
}