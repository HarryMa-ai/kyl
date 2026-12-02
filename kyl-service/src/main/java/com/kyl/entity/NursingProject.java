package com.kyl.entity;


/**
 * @author WanJl
 * @version 1.0
 * @title NursingProject
 * @description 护理项目实体类
 * @create 2025/1/10
 */

import com.baomidou.mybatisplus.annotation.TableName;
import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 护理项目实体类
 */
@Data
@Schema(description = "对应数据库中护理项目表结构")
@TableName("nursing_project")
public class NursingProject extends BaseEntity {

    /**
     * 护理名称
     */
    @Schema(description = "护理名称")
    private String name;

    /**
     * 排序
     */
    @Schema(description = "排序")
    private Integer orderNo;

    /**
     * 单位
     */
    @Schema(description = "单位")
    private String unit;

    /**
     * 价格
     */
    @Schema(description = "价格")
    private BigDecimal price;

    /**
     * 图片路径
     */
    @Schema(description = "图片路径")
    private String image;

    /**
     * 护理要求
     */
    @Schema(description = "护理要求")
    private String nursingRequirement;

    /**
     * 状态 （0：禁用，1：启用）
     */
    @Schema(description = "状态 （0：禁用，1：启用）")
    private Integer status;
}