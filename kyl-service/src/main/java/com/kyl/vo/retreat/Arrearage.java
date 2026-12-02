package com.kyl.vo.retreat;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 欠款 月度欠费
 * @author WanJl
 */
@Data
@Schema(description = "欠款(月度欠费)")
public class Arrearage {

    /**
     * 账单编码
     */
    @Schema(description = "账单编码")
    private String code;
    /**
     * 账单类型
     * 0:月度账单
     * 1:订单
     */
    @Schema(description = "账单类型(0:月度账单,1:订单)")
    private int type;

    /**
     * 账单月份
     */
    @Schema(description = "账单月份")
    private String billMonth;

    /**
     * 可退金额
     */
    @Schema(description = "可退金额")
    private BigDecimal amount;
}
