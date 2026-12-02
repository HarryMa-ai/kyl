package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "护理计划数据传输对象")
public class NursingPlanDto extends BaseDto {

    /**
     * 排序号
     */
    @Schema(description = "排序号")
    private Integer sortNo;

    /**
     * 计划名称
     */
    @Schema(description = "计划名称")
    private String planName;

    /**
     * 状态（0：禁用，1：启用）
     */
    @Schema(description = "状态（0：禁用，1：启用）")
    private Integer status;

    List<NursingProjectPlanDto> projectPlans;
}
