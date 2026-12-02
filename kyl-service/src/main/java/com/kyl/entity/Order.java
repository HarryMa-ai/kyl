package com.kyl.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseEntity;
import com.kyl.vo.*;
import com.kyl.vo.retreat.ElderVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Schema(description = "对应数据库中订单表结构")
public class Order extends BaseEntity {

    /**
     * 订单号
     */
    @Schema(description = "订单号")
    private Long tradingOrderNo;

    /**
     * 支付状态
     */
    @Schema(description = "支付状态")
    private Integer paymentStatus;

    /**
     * 订单金额
     */
    @Schema(description = "订单金额")
    private BigDecimal amount;

    /**
     * 退款金额
     */
    @Schema(description = "退款金额")
    private BigDecimal refund;

    /**
     * 是否退款
     */
    @Schema(description = "是否退款")
    private String isRefund;

    /**
     * 下单会员ID
     */
    @Schema(description = "下单会员ID")
    private Long memberId;

    /**
     * 项目ID
     */
    @Schema(description = "项目ID")
    private Long projectId;

    /**
     * 老人ID
     */
    @Schema(description = "老人ID")
    private Long elderId;

    /**
     * 预计到达时间
     */
    @Schema(description = "预计到达时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime estimatedArrivalTime;

    @Schema(description = "订单号")
    private String orderNo;

    /**
     * 原因
     */
    @Schema(description = "原因")
    private String reason;

    /**
     * 订单状态
     */
    @Schema(description = "订单状态")
    private Integer status;

    @Schema(description = "床位VO信息")
    private BedVo bedVo;

    @Schema(description = "老人VO信息")
    private ElderVo elderVo;

    @Schema(description = "会员VO信息")
    private MemberVo memberVo;

    @Schema(description = "护理项目VO信息")
    private NursingProjectVo nursingProjectVo;

    @Schema(description = "支付信息")
    private TradingVo tradingVo;

    @Schema(description = "退款记录")
    private RefundRecordVo refundRecordVo;

    @Schema(description = "执行记录")
    private NursingTaskVo nursingTaskVo;

    @Schema(description = "取消人类型 1前台 2后台")
    private Integer createType;
}
