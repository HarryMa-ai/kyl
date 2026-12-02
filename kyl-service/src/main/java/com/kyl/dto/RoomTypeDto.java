package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "房型信息")
public class RoomTypeDto extends BaseDto {

    /**
     * 房型名称
     */
    @Schema(description = "房型名称", example = "豪华大床房")
    private String name;

    /**
     * 床位数量
     */
    @Schema(description = "床位数量", example = "2")
    private Integer bedCount;

    /**
     * 床位费用
     */
    @Schema(description = "床位费用", example = "399.99")
    private BigDecimal price;

    /**
     * 介绍
     */
    @Schema(description = "介绍", example = "简短的房型介绍")
    private String introduction;

    /**
     * 照片
     */
    @Schema(description = "照片", example = "http://image.com/roomtype.jpg")
    private String photo;

    /**
     * 类型名称
     */
    @Schema(description = "类型名称", example = "豪华型")
    private String typeName;

    /**
     * 状态，0：禁用，1：启用
     */
    @Schema(description = "状态，0：禁用，1：启用", example = "1")
    private Integer status;
}
