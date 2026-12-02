package com.kyl.dto;

import com.kyl.entity.AccreditationRecord;
import com.kyl.entity.RescissionContract;
import com.kyl.vo.retreat.RetreatBillVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author WanJl
 */
@Data
@Schema(description = "退住数据传输对象")
public class RetreatDto {

    /**
     * 审核记录
     */
    private AccreditationRecord accreditationRecord;
    /**
     * 解除协议
     */
    private RescissionContract rescissionContract;

    /**
     * 退住编码
     */
    @Schema(description = "退住编码")
    private String code;

    /**
     * 操作人id
     */
    /**
     * 退住编码
     */
    @Schema(description = "操作人id")
    private String assigneeId;

    /**
     * 账单相关
     */
    private RetreatBillVo retreatBillVo;

    /**
     * 退住账单数据
     */
    @Schema(description = "退住账单数据")
    private String billJson;

    /**
     * 任务ID
     */
    @Schema(description = "任务ID")
    private String taskId;
}
