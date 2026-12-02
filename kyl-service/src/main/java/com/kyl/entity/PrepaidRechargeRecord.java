package com.kyl.entity;

import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 充值记录实体类
 */
@Data
@Schema(description = "对应数据库中充值记录表结构")
public class PrepaidRechargeRecord extends BaseEntity {
    /**
     * 主键id
     */
    @Schema(description = "主键id")
    private Long id;

    /**
     * 充值金额
     */
    @Schema(description = "充值金额")
    private BigDecimal rechargeAmount;

    /**
     * 充值凭证
     */
    @Schema(description = "充值凭证")
    private String rechargeVoucher;

    /**
     * 充值方式
     */
    @Schema(description = "充值方式")
    private String rechargeMethod;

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

    /**
     * 编号
     */
    @Schema(description = "编号")
    private String prepaidRechargeNo;

}
