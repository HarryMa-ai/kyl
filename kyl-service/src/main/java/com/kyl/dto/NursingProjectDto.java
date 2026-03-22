package com.kyl.dto;


import com.kyl.base.BaseDto;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author WanJl
 * @version 1.0
 * @title NursingProjectDto
 * @description 护理项目数据传输对象
 * @create 2025/1/10
 */
@Data
@ApiModel(value = "护理项目DTO",description = "护理项目数据传输对象")
public class NursingProjectDto extends BaseDto {

    /**
     * 名称
     */
    private String name;

    /**
     * 排序号
     */
    private Integer orderNo;

    /**
     * 单位
     */
    private String unit;

    /**
     * 价格
     */
    private BigDecimal price;

    /**
     * 图片
     */
    private String image;

    /**
     * 护理要求
     */
    private String nursingRequirement;

    /**
     * 状态（0：禁用，1：启用）
     */
    private Integer status;
}
