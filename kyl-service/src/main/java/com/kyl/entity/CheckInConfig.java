package com.kyl.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 入住配置实体类
 */
@Data
@ApiModel(value = "入住配置实体类", description="对应数据库中入住配置表结构")
public class CheckInConfig extends BaseEntity  {
    /**
     * 主键id
     */
    @ApiModelProperty(value = "主键")
    private Long id;

    /**
     * 老人id
     */
    @ApiModelProperty(value = "老人id")
    private Long elderId;

    /**
     * 入住开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "入住开始时间")
    private LocalDateTime checkInStartTime;

    /**
     * 入住结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "入住结束时间")
    private LocalDateTime checkInEndTime;

    /**
     * 护理等级id
     */
    @ApiModelProperty(value = "护理等级id")
    private Long nursingLevelId;

    /**
     * 床位号
     */
    @ApiModelProperty(value = "床位号")
    private String bedNo;

    /**
     * 费用开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "费用开始时间")
    private LocalDateTime costStartTime;

    /**
     * 费用结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "费用结束时间")
    private LocalDateTime costEndTime;

    /**
     * 押金金额
     */
    @ApiModelProperty(value = "押金金额")
    private BigDecimal depositAmount;

    /**
     * 护理费用
     */
    @ApiModelProperty(value = "护理费用")
    private BigDecimal nursingCost;

    /**
     * 床位费用
     */
    @ApiModelProperty(value = "床位费用")
    private BigDecimal bedCost;

    /**
     * 其他费用
     */
    @ApiModelProperty(value = "其他费用")
    private BigDecimal otherCost;

    /**
     * 医保支付金额
     */
    @ApiModelProperty(value = "医保支付金额")
    private BigDecimal medicalInsurancePayment;

    /**
     * 政府补贴金额
     */
    @ApiModelProperty(value = "政府补贴金额")
    private BigDecimal governmentSubsidy;

    /**
     * 护理等级
     */
    @ApiModelProperty(value = "护理等级")
    private NursingLevel nursingLevel;
}
