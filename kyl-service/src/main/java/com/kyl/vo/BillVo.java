package com.kyl.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseVo;
import com.kyl.vo.retreat.ElderVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Schema(description = "账单信息")
public class BillVo extends BaseVo {

    @Schema(description = "账单编号")
    private String billNo;

    @Schema(description = "账单类型（0：月度账单，1服务账单）")
    private Integer billType;

    @Schema(description = "账单月份")
    private String billMonth;

    @Schema(description = "老人ID")
    private Long elderId;

    @Schema(description = "账单金额")
    private BigDecimal billAmount;

    @Schema(description = "其他支付方式的金额")
    private BigDecimal otherAmount;

    @Schema(description = "应付金额")
    private BigDecimal payableAmount;

    @Schema(description = "缴费截止日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime paymentDeadline;

    @Schema(description = "交易状态 账单状态（0：未支付，1已支付, 2已关闭）")
    private Integer transactionStatus;

    @Schema(description = "账单开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime billStartTime;

    @Schema(description = "账单结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime billEndTime;

    @Schema(description = "账单总天数")
    private Integer totalDays;

    /**
     * 本期应付
     */
    @Schema(description = "本期应付")
    private BigDecimal currentCost;

    /**
     * 押金金额
     */
    @Schema(description = "押金金额")
    private BigDecimal depositAmount;

    /**
     * 预付款支付金额
     */
    @Schema(description = "预付款支付金额")
    private BigDecimal prepaidAmount;

    @Schema(description = "等级名称")
    private String lname;


    @Schema(description = "房间类型名称")
    private String typeName;

    @Schema(description = "老人")
    private ElderVo elderVo;

    @Schema(description = "入住配置")
    private CheckInConfigVo checkInConfigVo;


    @Schema(description = "交易号")
    private Long tradingOrderNo;

    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "订单ID")
    private Long orderId;

    @Schema(description = "支付记录")
    private List<TradingVo> tradingVo;

    @Schema(description = "退款记录")
    private RefundRecordVo refundRecordVo;

    @Schema(description = "总欠费金额")
    private BigDecimal total;

    @Schema(description = "床位")
    private BedVo bedVo;

    private String memberCreator;

}
