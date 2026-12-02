package com.kyl.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "对应数据库中房型表结构")
public class RoomType extends BaseEntity {

    /**
     * 房型名称
     */
    @Schema(description = "房型名称")
    private String name;

    /**
     * 床位数量
     */
    @Schema(description = "床位数量")
    private Integer bedCount;

    /**
     * 床位费用
     */
    @Schema(description = "床位费用")
    private BigDecimal price;

    /**
     * 介绍
     */
    @Schema(description = "介绍")
    private String introduction;

    /**
     * 照片
     */
    @Schema(description = "照片")
    private String photo;

    /**
     * 类型名称
     */
    @Schema(description = "类型名称")
    @TableField(exist = false)
    private String typeName;

    /**
     * 状态，0：禁用，1：启用
     */
    @Schema(description = "状态，0：禁用，1：启用")
    private Integer status;
}
