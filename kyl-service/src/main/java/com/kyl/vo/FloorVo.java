package com.kyl.vo;

import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class FloorVo extends BaseVo {

    @Schema(description = "楼层名称")
    private String name;

    @Schema(description = "楼层编号")
    private Integer code;

    @Schema(description = "房间")
    private List<RoomVo> roomVoList;

    @Schema(description = "绑定的智能设备id列表")
    private List<DeviceVo> deviceVos;
}
