package com.kyl.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "流程信息实体类", description = "对应数据库中流程信息表结构")
public class FlowInfo {
    @ApiModelProperty(value = "主键")
    private Long id;

    @ApiModelProperty(value = "流程名称")
    private String flowName;

    @ApiModelProperty(value = "流程key")
    private String flowKey;

    @ApiModelProperty(value = "流程文件路径")
    private String filePath;

    @ApiModelProperty(value = "流程状态，1- 没有部署  0- 已经部署")
    private Integer state;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;
}
