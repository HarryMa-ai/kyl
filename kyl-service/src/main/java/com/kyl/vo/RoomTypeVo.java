package com.kyl.vo;

import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class RoomTypeVo extends BaseVo {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "房型名称")
    private String name;

    @Schema(description = "床位数量")
    private Integer bedCount;

    @Schema(description = "房间数量")
    private Integer roomCount;

    @Schema(description = "床位费用")
    private BigDecimal price;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "介绍")
    private String introduction;

    @Schema(description = "照片")
    private String photo;

    @Schema(description = "状态，0：禁用，1：启用")
    private Integer status;
}
