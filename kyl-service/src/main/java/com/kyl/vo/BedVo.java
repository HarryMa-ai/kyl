package com.kyl.vo;

import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Schema(description = "床位VO")
public class BedVo extends BaseVo {

    @Schema(description = "床位编号")
    private String bedNumber;

    @Schema(description = "床位状态: 未入住0, 已入住1 入住申请中2", example = "0")
    private Integer bedStatus;

    @Schema(description = "房间ID")
    private Long roomId;

    @Schema(description = "排序号")
    private Integer sort;

    @Schema(description = "护理员名称")
    private List<String> nursingNames;

    @Schema(description = "护理员Id")
    private List<Long> nursingIds;

    @Schema(description = "护理员")
    private List<UserVo> userVos;

    @Schema(description = "老人姓名")
    private String name;

    @Schema(description = "入住配置")
    private CheckInConfigVo checkInConfigVo;

    @Schema(description = "楼层名称")
    private String floorName;

    @Schema(description = "楼层Id")
    private Long floorId;

    @Schema(description = "房间类型名称")
    private String typeName;

    @Schema(description = "房间编号")
    private String code;

    @Schema(description = "床位费用")
    private BigDecimal price;

    @Schema(description = "老人ID")
    private Long elderId;

    @Schema(description = "绑定的智能设备id列表")
    private List<DeviceVo> deviceVos;

    private Integer status = 0;

    @Schema(description = "等级名称")
    private String lname;

}
