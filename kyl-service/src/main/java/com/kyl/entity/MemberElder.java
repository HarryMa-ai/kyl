package com.kyl.entity;

import com.kyl.base.BaseEntity;
import com.kyl.vo.BedVo;
import com.kyl.vo.DeviceVo;
import com.kyl.vo.RoomVo;
import com.kyl.vo.retreat.ElderVo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 客户老人关联实体类
 */
@Data
@ApiModel(value = "客户老人实体类", description = "对应数据库中客户老人表结构")
public class MemberElder extends BaseEntity {

    /**
     * 客户id
     */
    @ApiModelProperty(value = "客户id")
    private Long memberId;

    /**
     * 老人id
     */
    @ApiModelProperty(value = "老人id")
    private Long elderId;

    @ApiModelProperty(value = "老人信息VO实体")
    private ElderVo elderVo;

    @ApiModelProperty(value = "床位信息VO实体")
    private BedVo bedVo;

    @ApiModelProperty(value = "房间信息VO实体")
    private RoomVo roomVo;

    @ApiModelProperty(value = "绑定的智能设备id列表")
    private List<DeviceVo> deviceVos;


}

