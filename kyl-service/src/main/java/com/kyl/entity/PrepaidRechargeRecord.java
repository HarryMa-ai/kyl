package com.kyl.entity;

import com.kyl.base.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 充值记录实体类
 */
@Data
@ApiModel(value = "充值记录实体类", description="对应数据库中充值记录表结构")
public class PrepaidRechargeRecord extends BaseEntity {
    /**
     * 主键id
     */
    @ApiModelProperty(value = "主键id")
    private Long id;

    /**
     * 充值金额
     */
    @ApiModelProperty(value = "充值金额")
    private BigDecimal rechargeAmount;

    /**
     * 充值凭证
     */
    @ApiModelProperty(value = "充值凭证")
    private String rechargeVoucher;

    /**
     * 充值方式
     */
    @ApiModelProperty(value = "充值方式")
    private String rechargeMethod;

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

    /**
     * 编号
     */
    @ApiModelProperty(value = "编号")
    private String prepaidRechargeNo;

}
