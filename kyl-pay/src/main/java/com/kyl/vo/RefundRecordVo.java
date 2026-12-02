package com.kyl.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 *
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "RefundRecordVo对象")
public class RefundRecordVo extends BaseVo {

    private static final long serialVersionUID = 1L;

    @Builder
    public RefundRecordVo(Long id, String dataState, Long tradingOrderNo, Long productOrderNo, Long refundNo, Long enterpriseId, Long storeId, String tradingChannel, Integer refundStatus, String refundCode, String refundMsg, String memo, BigDecimal refundAmount,Integer orderStatus) {
        super(id, dataState);
        this.tradingOrderNo = tradingOrderNo;
        this.productOrderNo = productOrderNo;
        this.refundNo = refundNo;
        this.enterpriseId = enterpriseId;
        this.storeId = storeId;
        this.tradingChannel = tradingChannel;
        this.refundStatus = refundStatus;
        this.refundCode = refundCode;
        this.refundMsg = refundMsg;
        this.memo = memo;
        this.refundAmount = refundAmount;
        this.orderStatus = orderStatus;
    }

    @Schema(description = "交易系统订单号【对于三方来说：商户订单】")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long tradingOrderNo;

    @Schema(description = "业务系统订单号")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long productOrderNo;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(description = "本次退款订单号")
    private Long refundNo;

    @Schema(description = "本次退款订单号 字符串")
    private String refundNoStr;

    @Schema(description = "商户号")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long enterpriseId;

    @Schema(description = "门店主键id")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long storeId;

    @Schema(description = "退款渠道【支付宝、微信、现金】")
    private String tradingChannel;

    @Schema(description = "退款状态【成功：2,进行中：1, 失败：3】")
    private Integer refundStatus;

    @Schema(description = "返回编码")
    private String refundCode;

    @Schema(description = "返回信息")
    private String refundMsg;

    @Schema(description = "备注【订单门店，桌台信息】")
    private String memo;

    @Schema(description = "本次退款金额")
    private BigDecimal refundAmount;

    /**
     * 开始时间
     */
    @Schema(description = "开始时间")
    private Integer orderStatus;

    /**
     * 开始时间
     */
    @Schema(description = "开始时间")
    private LocalDateTime startTime;
    /**
     * 结束时间
     */
    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    @Schema(description = "页码")
    private int pageNum = 1;
    @Schema(description = "页大小")
    private int pageSize = 10;


    @Schema(description = "订单编码")
    private String orderNo;

}
