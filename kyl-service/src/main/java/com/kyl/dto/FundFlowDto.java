package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "前端传入的参数对象")
public class FundFlowDto extends BaseDto {

    @Schema(description = "余额类型")
    private Integer balanceType;

    @Schema(description = "资金流向")
    private Integer fundDirection;

    @Schema(description = "关联单据号")
    private String relatedBillNo;

    @Schema(description = "资金流水原因")
    private String flowReason;

    @Schema(description = "金额")
    private BigDecimal amount;

    @Schema(description = "老人ID")
    private Long elderId;

    @Schema(description = "老人姓名")
    private String elderName;

    @Schema(description = "床位号")
    private String bedNo;

}
