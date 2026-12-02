package com.kyl.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author WanJl
 */
@Data
@Schema(description = "退住单退款凭证")
public class RefundVoucherDto {

    /**
     * 退款渠道【支付宝、微信、现金】
     */
    @Schema(description = "退款渠道【支付宝、微信、现金】")
    private String tradingChannel;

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
     * 退住单编码
     */
    @Schema(description = "退住单编码")
    private String retreatCode;

    /**
     * 退款金额
     */
    @Schema(description = "退款金额")
    private BigDecimal refundAmount;

}
