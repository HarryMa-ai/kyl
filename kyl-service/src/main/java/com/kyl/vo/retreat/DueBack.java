package com.kyl.vo.retreat;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 费用应退  （月度账单+微服务的订单）
 * @author WanJl
 */
@Data
@Schema(description = "费用应退(月度账单+微服务的订单)")
public class DueBack {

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

    /**
     * 护理项目
     */
    @Schema(description = "护理项目")
    private String nursingName;

    /**
     * 实退金额
     */
    @Schema(description = "实退金额")
    private BigDecimal realAmount;

    /**
     * 调整备注
     */
    @Schema(description = "调整备注")
    private String remark;


    @Schema(description = "订单号")
    private Long tradingOrderNo;

    /**
     * 退住天数
     */
    private Integer surplusDay;

    /**
     * 退住天数
     */
    private Integer realDay;

    /**
     * 退住天数
     */
    private Integer dueBackDay;
}
