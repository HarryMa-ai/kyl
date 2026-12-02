package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "充值记录数据传输对象")
public class PrepaidRechargeRecordDto extends BaseDto {

    @Schema(description = "充值金额", example = "100.00")
    private BigDecimal rechargeAmount;

    @Schema(description = "充值凭证")
    private String rechargeVoucher;

    @Schema(description = "充值方式")
    private String rechargeMethod;

    @Schema(description = "老人ID", example = "1")
    private Long elderId;

    @Schema(description = "老人姓名")
    private String elderName;

    @Schema(description = "床位号")
    private String bedNo;
}
