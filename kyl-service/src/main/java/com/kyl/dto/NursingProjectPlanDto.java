package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "护理项目计划数据传输对象")
public class NursingProjectPlanDto extends BaseDto {

    /**
     * 计划id
     */
    @Schema(description = "计划id")
    private Long planId;

    /**
     * 项目id
     */
    @Schema(description = "项目id")
    private Long projectId;

    /**
     * 计划执行时间
     */
    @Schema(description = "计划执行时间")
    private String executeTime;

    /**
     * 执行周期
     */
    @Schema(description = "执行周期  0 天 1 周 2月")
    private Integer executeCycle;

    /**
     * 执行频次
     */
    @Schema(description = "执行频次")
    private Integer executeFrequency;
}

