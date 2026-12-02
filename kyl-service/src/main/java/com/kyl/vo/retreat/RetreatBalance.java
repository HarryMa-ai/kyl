package com.kyl.vo.retreat;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 余额（押金+预缴款）
 * @author WanJl
 */
@Data
@Schema(description = "余额(押金+预缴款)")
public class RetreatBalance {

    /**
     * 押金
     */
    @Schema(description = "押金")
    private BigDecimal depositAmount;

    /**
     * 预缴款
     */
    @Schema(description = "预缴款")
    private BigDecimal prepaidAmount;
}
