package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "客房信息")
public class RoomDto extends BaseDto {

    /**
     * 客房编号
     */
    @Schema(description = "客房编号")
    private String code;

    /**
     * 客房排序
     */
    @Schema(description = "客房排序")
    private Integer sort;

    /**
     * 客房类型名称
     */
    @Schema(description = "客房类型名称")
    private String typeName;

    /**
     * 楼层id
     */
    @Schema(description = "楼层id")
    private Long floorId;
}
