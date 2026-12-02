package com.kyl.entity;

import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "对应数据库中楼层表结构")
public class Floor extends BaseEntity {

    /**
     * 楼层名称
     */
    @Schema(description = "楼层名称")
    private String name;

    /**
     * 楼层编号
     */
    @Schema(description = "楼层编号")
    private Integer code;
}

