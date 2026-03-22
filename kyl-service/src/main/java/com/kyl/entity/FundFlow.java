package com.kyl.entity;

import com.kyl.base.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;


/**
 * 资金流水实体类
 */
@Data
@ApiModel(value = "资金流水实体类", description="对应数据库中资金流水表结构")
public class FundFlow extends BaseEntity {
    /**
     * 主键id
     */
    @ApiModelProperty(value = "主键id")
    private Long id;

    /**
     * 余额类型
     */
    @ApiModelProperty(value = "余额类型")
    private Integer balanceType;

    /**
     * 资金流向
     */
    @ApiModelProperty(value = "资金流向")
    private Integer fundDirection;

    /**
     * 相关单据号
     */
    @ApiModelProperty(value = "相关单据号")
    private String relatedBillNo;

    /**
     * 流水原因
     */
    @ApiModelProperty(value = "流水原因")
    private String flowReason;

    /**
     * 金额
     */
    @ApiModelProperty(value = "金额")
    private BigDecimal amount;

    /**
     * 老人id
     */
    @ApiModelProperty(value = "老人id")
    private Long elderId;

    /**
     * 老人姓名
     */
    @ApiModelProperty(value = "老人姓名")
    private String elderName;

    /**
     * 床位号
     */
    @ApiModelProperty(value = "床位号")
    private String bedNo;
}

