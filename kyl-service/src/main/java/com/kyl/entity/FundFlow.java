package com.kyl.entity;

import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;


/**
 * 资金流水实体类
 */
@Data
@Schema(description = "对应数据库中资金流水表结构")
public class FundFlow extends BaseEntity {
    /**
     * 主键id
     */
    @Schema(description = "主键id")
    private Long id;

    /**
     * 余额类型
     */
    @Schema(description = "余额类型")
    private Integer balanceType;

    /**
     * 资金流向
     */
    @Schema(description = "资金流向")
    private Integer fundDirection;

    /**
     * 相关单据号
     */
    @Schema(description = "相关单据号")
    private String relatedBillNo;

    /**
     * 流水原因
     */
    @Schema(description = "流水原因")
    private String flowReason;

    /**
     * 金额
     */
    @Schema(description = "金额")
    private BigDecimal amount;

    /**
     * 老人id
     */
    @Schema(description = "老人id")
    private Long elderId;

    /**
     * 老人姓名
     */
    @Schema(description = "老人姓名")
    private String elderName;

    /**
     * 床位号
     */
    @Schema(description = "床位号")
    private String bedNo;
}

