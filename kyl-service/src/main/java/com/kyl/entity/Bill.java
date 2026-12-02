package com.kyl.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseEntity;
import com.kyl.vo.BedVo;
import com.kyl.vo.CheckInConfigVo;
import com.kyl.vo.retreat.ElderVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;


/**
 * 账单实体类
 */
@Data
@Schema(description = "对应数据库中账单表结构")
public class Bill extends BaseEntity {

    @Schema(description = "账单id")
    private Long id;

    @Schema(description = "账单编号")
    private String billNo;

    @Schema(description = "账单类型")
    private Integer billType;

    @Schema(description = "账单月份")
    private String billMonth;

    @Schema(description = "老人id")
    private Long elderId;

    @Schema(description = "账单金额")
    private BigDecimal billAmount;

    @Schema(description = "应付金额")
    private BigDecimal payableAmount;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "缴费截止日期")
    private LocalDateTime paymentDeadline;

    @Schema(description = "交易状态")
    private Integer transactionStatus;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "账单开始时间")
    private LocalDateTime billStartTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "账单结束时间")
    private LocalDateTime billEndTime;

    @Schema(description = "账单总天数")
    private Integer totalDays;

    @Schema(description = "本期应付")
    private BigDecimal currentCost;

    @Schema(description = "押金金额")
    private BigDecimal depositAmount;

    @Schema(description = "预付款支付金额")
    private BigDecimal prepaidAmount;

    @Schema(description = "交易订单号")
    private Long tradingOrderNo;

    @Schema(description = "等级名称")
    private String lname;

    @Schema(description = "房间类型名称")
    private String typeName;

    private ElderVo elderVo;

    @Schema(description = "总欠费金额")
    private BigDecimal total;

    @Schema(description = "入住配置")
    private CheckInConfigVo checkInConfigVo;

    @Schema(description = "床位信息")
    private BedVo bedVo;
}
