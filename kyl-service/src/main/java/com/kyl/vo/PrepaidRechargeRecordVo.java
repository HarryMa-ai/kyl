package com.kyl.vo;

import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "预付费充值记录")
public class PrepaidRechargeRecordVo extends BaseVo {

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

    /**
     * 编号
     */
    @Schema(description = "编号")
    private String prepaidRechargeNo;
}
