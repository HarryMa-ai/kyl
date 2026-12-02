package com.kyl.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseVo;
import com.kyl.vo.retreat.ElderVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Schema(description = "订单信息")
public class OrderVo extends BaseVo {

    @Schema(description = "交易号")
    private Long tradingOrderNo;

    @Schema(description = "支付状态 1未付 2已付 3已关闭")
    private Integer paymentStatus;

    @Schema(description = "订单金额")
    private BigDecimal amount;

    @Schema(description = "退款金额")
    private BigDecimal refund;

    @Schema(description = "是否退款")
    private String isRefund;

    @Schema(description = "下单会员ID")
    private Long memberId;

    @Schema(description = "项目ID")
    private Long projectId;

    @Schema(description = "老人ID")
    private Long elderId;

    @Schema(description = "预计到达时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime estimatedArrivalTime;

    @Schema(description = "订单编码")
    private String orderNo;

    @Schema(description = "原因")
    private String reason;

    @Schema(description = "订单状态 0待支付 1待执行 2已执行 3已完成 4已关闭 5已退款")
    private Integer status;

    @Schema(description = "老人信息")
    private ElderVo elderVo;

    @Schema(description = "下单人信息")
    private MemberVo memberVo;

    @Schema(description = "护理项目")
    private NursingProjectVo nursingProjectVo;

    @Schema(description = "床位")
    private BedVo bedVo;

    @Schema(description = "支付信息")
    private TradingVo tradingVo;

    @Schema(description = "退款记录")
    private RefundRecordVo refundRecordVo;

    @Schema(description = "执行记录")
    private NursingTaskVo nursingTaskVo;
}
