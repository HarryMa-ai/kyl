package com.kyl.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Schema(description = "前端传入的参数对象")
public class BalanceDto extends BaseDto {

    @Schema(description = "预付款余额")
    private BigDecimal prepaidBalance;

    @Schema(description = "押金金额")
    private BigDecimal depositAmount;

    @Schema(description = "欠费金额")
    private BigDecimal arrearsAmount;

    @Schema(description = "缴费截止日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime paymentDeadline;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "老人ID")
    private Long elderId;

    @Schema(description = "老人姓名")
    private String elderName;

    @Schema(description = "床位号")
    private String bedNo;

}
