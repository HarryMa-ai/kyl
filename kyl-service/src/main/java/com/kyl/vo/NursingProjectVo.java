package com.kyl.vo;

import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 护理项目视图对象
 */
@Data
public class NursingProjectVo extends BaseVo {

    @Schema(description = "名称")
    private String name;

    @Schema(description = "排序号")
    private Integer orderNo;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "价格")
    private BigDecimal price;

    @Schema(description = "图片")
    private String image;

    @Schema(description = "护理要求")
    private String nursingRequirement;

    @Schema(description = "状态（0：禁用，1：启用）")
    private Integer status;

    @Schema(description = "护理项目绑到计划的个数")
    private Integer count;
}
