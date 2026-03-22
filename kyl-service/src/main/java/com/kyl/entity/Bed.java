package com.kyl.entity;

import com.kyl.base.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "床位实体类", description="对应数据库中床位表结构")
public class Bed extends BaseEntity {


    @ApiModelProperty("床位编号")
    private String bedNumber;

    @ApiModelProperty(value = "床位状态: 未入住0, 已入住1",example = "0")
    private Integer bedStatus;

    @ApiModelProperty("房间ID")
    private Long roomId;

    @ApiModelProperty(value = "排序号")
    private Integer sort;
}
