package com.kyl.vo.retreat;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 未缴（订单）
 * @author WanJl
 */
@Data
@Schema(description = "未缴（订单）")
public class Unpaid {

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
     * 可退金额
     */
    @Schema(description = "可退金额")
    private BigDecimal amount;

    /**
     * 护理项目
     */
    @Schema(description = "护理项目")
    private String nursingName;

}
