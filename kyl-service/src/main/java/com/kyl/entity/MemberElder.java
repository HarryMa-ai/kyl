package com.kyl.entity;

import com.kyl.base.BaseEntity;
import com.kyl.vo.BedVo;
import com.kyl.vo.DeviceVo;
import com.kyl.vo.RoomVo;
import com.kyl.vo.retreat.ElderVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 客户老人关联实体类
 */
@Data
@Schema(description = "对应数据库中客户老人表结构")
public class MemberElder extends BaseEntity {

    /**
     * 客户id
     */
    @Schema(description = "客户id")
    private Long memberId;

    /**
     * 老人id
     */
    @Schema(description = "老人id")
    private Long elderId;

    @Schema(description = "老人信息VO实体")
    private ElderVo elderVo;

    @Schema(description = "床位信息VO实体")
    private BedVo bedVo;

    @Schema(description = "房间信息VO实体")
    private RoomVo roomVo;

    @Schema(description = "绑定的智能设备id列表")
    private List<DeviceVo> deviceVos;


}

