package com.kyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 实体类：NursingPlan（护理计划）
 */
@Schema(description = "对应数据库中护理计划表结构")
@Data
@TableName("nursing_plan")
public class NursingPlan extends BaseEntity {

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


}
