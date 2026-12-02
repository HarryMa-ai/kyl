package com.kyl.entity;

import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "对应数据库中床位表结构")
public class Bed extends BaseEntity {


    @Schema(description = "床位编号")
    private String bedNumber;

    @Schema(description = "床位状态: 未入住0, 已入住1", example = "0")
    private Integer bedStatus;

    @Schema(description = "房间ID")
    private Long roomId;

    @Schema(description = "排序号")
    private Integer sort;
}
