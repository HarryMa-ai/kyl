package com.kyl.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kyl.base.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 实体类：NursingLevel（护理等级）
 */
@Data
@ApiModel(value = "护理等级实体类", description="对应数据库中护理等级表结构")
@TableName("nursing_level")
public class NursingLevel extends BaseEntity {

    /**
     * 等级名称
     */
    @ApiModelProperty(value = "等级名称")
    private String name;

    /**
     * 护理计划ID
     */
    @ApiModelProperty(value = "护理计划ID")
    @TableField("lplan_id")
    private Long planId;

    /**
     * 护理费用
     */
    @ApiModelProperty(value = "护理费用")
    private BigDecimal fee;

    /**
     * 状态（0：禁用，1：启用）
     */
    @ApiModelProperty(value = "状态（0：禁用，1：启用）")
    private Integer status;

    /**
     * 等级说明
     */
    @ApiModelProperty(value = "等级说明")
    private String description;
}
