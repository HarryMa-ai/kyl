
package com.kyl.vo;

import com.kyl.base.BaseVo;
import com.kyl.vo.retreat.ElderVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 客户老人关联实体类
 */
@Data
@Schema(description = "客户老人关联实体类")
public class MemberElderVo extends BaseVo {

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

    @Schema(description = "老人")
    private ElderVo elderVo;

    @Schema(description = "床位")
    private BedVo bedVo;

    @Schema(description = "房间")
    private RoomVo roomVo;

    @Schema(description = "绑定的智能设备id列表")
    private List<DeviceVo> deviceVos;
}


