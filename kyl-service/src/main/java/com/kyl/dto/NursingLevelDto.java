package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "前端传入的参数对象")
public class NursingLevelDto extends BaseDto {

    /**
     * 等级名称
     */
    @Schema(description = "等级名称")
    private String name;

    /**
     * 护理计划名称
     */
    @Schema(description = "护理计划名称")
    private String planName;

    /**
     * 护理计划ID
     */
    @Schema(description = "护理计划ID")
    private Long planId;

    /**
     * 护理费用
     */
    @Schema(description = "护理费用")
    private BigDecimal fee;

    /**
     * 状态（0：禁用，1：启用）
     */
    @Schema(description = "状态（0：禁用，1：启用）")
    private Integer status;

    /**
     * 等级说明
     */
    @Schema(description = "等级说明")
    private String description;
}

