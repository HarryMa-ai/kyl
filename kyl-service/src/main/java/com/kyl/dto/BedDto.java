package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "前端传入的参数对象")
public class BedDto extends BaseDto {
    /**
     * 床位编号
     */
    @Schema(description = "床位编号")
    private String bedNumber;

    /**
     * 床位状态: 未入住0, 已入住1
     */
    @Schema(description = "床位状态: 未入住0, 已入住1", example = "0")
    private Integer bedStatus;

    /**
     * 房间ID
     */
    @Schema(description = "房间ID")
    private Long roomId;

    /**
     * 排序号
     */
    @Schema(description = "排序号")
    private Integer sort;
}
