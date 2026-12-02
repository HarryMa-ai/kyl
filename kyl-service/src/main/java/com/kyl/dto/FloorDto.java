package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "前端传入的参数对象")
public class FloorDto extends BaseDto {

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
