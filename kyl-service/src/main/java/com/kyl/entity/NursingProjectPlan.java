package com.kyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * NursingProjectPlan类用于表示护理项目计划的实体类，它继承了BaseEntity类。
 * 该类主要用于处理与护理项目计划相关的数据和操作。
 */
@Data
@Schema(description = "对应数据库中护理计划项目表结构，该表为护理计划表中的护理项目信息")
@TableName("nursing_project_plan")
public class NursingProjectPlan extends BaseEntity {

    /**
     * 计划id，用于唯一标识一个护理项目计划。
     */
    @Schema(description = "计划id")
    private Long planId;

    /**
     * 项目id，表示该计划所属的护理项目的标识。
     */
    @Schema(description = "项目id")
    private Long projectId;

    /**
     * 计划执行时间，表示该护理项目计划预期的执行时间。
     */
    @Schema(description = "计划执行时间")
    private String executeTime;

    /**
     * 执行周期，表示该护理项目计划的周期性执行间隔。
     */
    @Schema(description = "执行周期")
    private Integer executeCycle;

    /**
     * 执行频次，表示在执行周期内该护理项目计划被执行的次数。
     */
    @Schema(description = "执行频次")
    private Integer executeFrequency;
}
