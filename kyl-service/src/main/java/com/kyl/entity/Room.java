package com.kyl.entity;

import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "对应数据库中房间表结构")
public class Room extends BaseEntity {

    /**
     * 房间编号
     */
    @Schema(description = "房间编号")
    private String code;

    /**
     * 排序号
     */
    @Schema(description = "排序号")
    private Integer sort;

    /**
     * 房间类型名称
     */
    @Schema(description = "房间类型名称")
    private String typeName;

    /**
     * 楼层id
     */
    @Schema(description = "楼层id")
    private Long floorId;

}
