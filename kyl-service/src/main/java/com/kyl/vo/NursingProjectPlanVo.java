package com.kyl.vo;

import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "护理项目计划VO")
public class NursingProjectPlanVo extends BaseVo {

    /**
     * 计划id
     */
    private Long planId;

    /**
     * 项目id
     */
    private Long projectId;

    @Schema(description = "计划执行时间")
    private String executeTime;

    @Schema(description = "执行周期  0 天 1 周 2月")
    private Integer executeCycle;

    @Schema(description = "执行频次")
    private Integer executeFrequency;

    @Schema(description = "项目名称")
    private String projectName;
}
