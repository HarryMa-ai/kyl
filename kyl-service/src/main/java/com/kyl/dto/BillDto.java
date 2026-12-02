package com.kyl.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Schema(description = "前端传入的参数对象")
public class BillDto extends BaseDto {

    @Schema(description = "账单编号")
    private String billNo;

    @Schema(description = "账单类型")
    private Integer billType;

    @Schema(description = "账单月份 yyyy-mm-dd")
    private String billMonth;

    @Schema(description = "老人ID")
    private Long elderId;

    @Schema(description = "账单金额")
    private BigDecimal billAmount;

    @Schema(description = "应付金额")
    private BigDecimal payableAmount;

    @Schema(description = "缴费截止日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime paymentDeadline;

    @Schema(description = "账单状态（0：未支付，1已支付, 2已关闭）")
    private Integer transactionStatus;

    @Schema(description = "账单开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime billStartTime;

    @Schema(description = "账单结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime billEndTime;

    @Schema(description = "账单总天数")
    private Integer totalDays;

    @Schema(description = "交易号")
    private Long tradingOrderNo;

    @Schema(description = "等级名称")
    private String lname;


    @Schema(description = "房间类型名称")
    private String typeName;

}
