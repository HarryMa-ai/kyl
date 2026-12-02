package com.kyl.vo;

import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "护理计划")
public class NursingPlanVo extends BaseVo {
    /**
     * 排序号
     */
    @Schema(description = "护理计划排序号")
    private Integer sortNo;

    @Schema(description = "护理计划名称")
    private String planName;


    @Schema(description = "状态（0：禁用，1：启用）")
    private Integer status;

    @Schema(description = "护理计划项目计划列表")
    List<NursingProjectPlanVo> projectPlans;

    @Schema(description = "护理等级id")
    private Long lid;

    @Schema(description = "护理等级绑定数量")
    private Integer count;
}
