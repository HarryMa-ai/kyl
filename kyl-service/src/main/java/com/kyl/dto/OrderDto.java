package com.kyl.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Schema(description = "前端传入的参数对象")
public class OrderDto extends BaseDto {

    @Schema(description = "支付状态")
    private Byte paymentStatus;

    @Schema(description = "订单金额")
    private BigDecimal amount;

    @Schema(description = "项目ID")
    private Long projectId;

    @Schema(description = "老人ID")
    private Long elderId;

    @Schema(description = "预计到达时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime estimatedArrivalTime;

}

