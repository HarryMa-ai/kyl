package com.kyl.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
@Schema(description = "对应数据库中流程信息表结构")
public class FlowInfo {
    @Schema(description = "主键")
    private Long id;

    @Schema(description = "流程名称")
    private String flowName;

    @Schema(description = "流程key")
    private String flowKey;

    @Schema(description = "流程文件路径")
    private String filePath;

    @Schema(description = "流程状态，1- 没有部署  0- 已经部署")
    private Integer state;

    @Schema(description = "创建时间")
    private Date createTime;
}
