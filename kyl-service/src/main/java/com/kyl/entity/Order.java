package com.kyl.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseEntity;
import com.kyl.vo.*;
import com.kyl.vo.retreat.ElderVo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@ApiModel(value = "订单实体类", description="对应数据库中订单表结构")
public class Order extends BaseEntity {

    /**
     * 订单号
     */
    @ApiModelProperty(value = "订单号")
    private Long tradingOrderNo;

    /**
     * 支付状态
     */
    @ApiModelProperty(value = "支付状态")
    private Integer paymentStatus;

    /**
     * 订单金额
     */
    @ApiModelProperty(value = "订单金额")
    private BigDecimal amount;

    /**
     * 退款金额
     */
    @ApiModelProperty(value = "退款金额")
    private BigDecimal refund;

    /**
     * 是否退款
     */
    @ApiModelProperty(value = "是否退款")
    private String isRefund;

    /**
     * 下单会员ID
     */
    @ApiModelProperty(value = "下单会员ID")
    private Long memberId;

    /**
     * 项目ID
     */
    @ApiModelProperty(value = "项目ID")
    private Long projectId;

    /**
     * 老人ID
     */
    @ApiModelProperty(value = "老人ID")
    private Long elderId;

    /**
     * 预计到达时间
     */
    @ApiModelProperty(value = "预计到达时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime estimatedArrivalTime;

    @ApiModelProperty(value = "订单号")
    private String orderNo;

    /**
     * 原因
     */
    @ApiModelProperty(value = "原因")
    private String reason;

    /**
     * 订单状态
     */
    @ApiModelProperty(value = "订单状态")
    private Integer status;

    @ApiModelProperty(value = "床位VO信息")
    private BedVo bedVo;

    @ApiModelProperty(value = "老人VO信息")
    private ElderVo elderVo;

    @ApiModelProperty(value = "会员VO信息")
    private MemberVo memberVo;

    @ApiModelProperty(value = "护理项目VO信息")
    private NursingProjectVo nursingProjectVo;

    @ApiModelProperty(value = "支付信息")
    private TradingVo tradingVo;

    @ApiModelProperty(value = "退款记录")
    private RefundRecordVo refundRecordVo;

    @ApiModelProperty(value = "执行记录")
    private NursingTaskVo nursingTaskVo;

    @ApiModelProperty(value = "取消人类型 1前台 2后台")
    private Integer createType;
}
