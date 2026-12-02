package com.kyl.vo;

import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "护理等级VO类")
public class NursingLevelVo extends BaseVo {

    @Schema(description = "等级名称")
    private String name;

    @Schema(description = "护理计划名称")
    private String planName;

    @Schema(description = "护理计划ID")
    private Long planId;

    @Schema(description = "护理费用")
    private BigDecimal fee;

    @Schema(description = "状态（0：禁用，1：启用）")
    private Integer status;

    @Schema(description = "等级说明")
    private String description;

    @Schema(description = "配置ID")
    private Long cid;
}
