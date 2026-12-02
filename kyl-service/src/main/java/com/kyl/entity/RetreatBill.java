package com.kyl.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 退住账单实体类
 *
 * @author WanJl
 */
@Data
@Schema(description = "对应数据库中退住账单表结构")
public class RetreatBill implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @Schema(description = "主键")
    private Long id;

    /**
     * 账单json数据
     */
    @Schema(description = "账单json数据")
    private String billJson;

    /**
     * 创建人
     */
    @Schema(description = "创建人")
    private Long createBy;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    /**
     * 老人ID
     */
    @Schema(description = "老人ID")
    private Long elderId;

    /**
     * 是否退款
     */
    @Schema(description = "是否退款")
    private Integer isRefund;

    /**
     * 退款金额
     */
    @Schema(description = "退款金额")
    private BigDecimal refundAmount;

    /**
     * 退款凭证URL
     */
    @Schema(description = "退款凭证URL")
    private String refundVoucherUrl;

    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remark;

    /**
     * 退住id
     */
    @Schema(description = "退住id")
    private Long retreatId;

    /**
     * 支付渠道
     */
    @Schema(description = "支付渠道")
    private String tradingChannel;

    /**
     * 更新人
     */
    @Schema(description = "更新人")
    private Long updateBy;

    /**
     * 更新时间
     */
    @Schema(description = "更新时间")
    private LocalDateTime updateTime;


}
