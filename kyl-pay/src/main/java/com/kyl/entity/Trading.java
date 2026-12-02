package com.kyl.entity;


import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 交易订单表
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Trading extends BaseEntity {

    private static final long serialVersionUID = -3427581867070559590L;

    @Schema(description = "openId标识")
    private String openId;

    @Schema(description = "业务系统订单号")
    private Long productOrderNo;

    @Schema(description = "交易系统订单号【对于三方来说：商户订单】")
    private Long tradingOrderNo;

    @Schema(description = "支付渠道【支付宝、微信、现金、免单挂账】")
    private String tradingChannel;

    @Schema(description = "交易类型【1账单，2订单】")
    private String tradingType;

    @Schema(description = "交易单状态【DFK待付款,FKZ付款中,QXDD取消订单,YJS已结算,MD免单,GZ挂账】")
    private Integer tradingState;

    @Schema(description = "收款人姓名")
    private String payeeName;

    @Schema(description = "收款人账户ID")
    private Long payeeId;

    @Schema(description = "付款人姓名")
    private String payerName;

    @Schema(description = "付款人Id")
    private Long payerId;

    @Schema(description = "交易金额")
    private BigDecimal tradingAmount;

    @Schema(description = "退款金额【付款后】")
    private BigDecimal refund;

    @Schema(description = "是否有退款：YES，NO")
    private String isRefund;

    @Schema(description = "第三方交易返回编码【最终确认交易结果】")
    private String resultCode;

    @Schema(description = "第三方交易返回提示消息【最终确认交易信息】")
    private String resultMsg;

    @Schema(description = "第三方交易返回信息json【分析交易最终信息】")
    private String resultJson;

    @Schema(description = "统一下单返回编码")
    private String placeOrderCode;

    @Schema(description = "统一下单返回信息")
    private String placeOrderMsg;

    @Schema(description = "统一下单返回信息json【用于生产二维码、Android ios唤醒支付等】")
    private String placeOrderJson;

    @Schema(description = "商户号")
    private Long enterpriseId;

    @Schema(description = "备注【订单门店，桌台信息】")
    private String memo;

    @Schema(description = "二维码base64数据")
    private String qrCode;

    @Schema(description = "是否有效")
    protected String enableFlag;

    String phone;

    private String memberCreator;


}
