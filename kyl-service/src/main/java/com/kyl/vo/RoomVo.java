package com.kyl.vo;

import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Schema(description = "房间信息")
public class RoomVo extends BaseVo {

    @Schema(description = "房间id")
    private Long id;

    @Schema(description = "房间编号")
    private String code;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "房间类型名称")
    private String typeName;

    @Schema(description = "楼层id")
    private Long floorId;

    @Schema(description = "楼层名称")
    private String floorName;

    @Schema(description = "床位")
    private List<BedVo> bedVoList;

    @Schema(description = "入住率")
    private Double occupancyRate;

    @Schema(description = "总床位数")
    private Integer totalBeds;

    @Schema(description = "入住床位数")
    private Integer occupiedBeds;

    @Schema(description = "绑定的智能设备id列表")
    private List<DeviceVo> deviceVos;

    @Schema(description = "状态: 0:空闲 1:已入住 2:已满")
    private Integer status;

    @Schema(description = "床位费用")
    private BigDecimal price;
}
