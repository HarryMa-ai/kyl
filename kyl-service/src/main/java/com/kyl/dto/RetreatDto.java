package com.kyl.dto;

import com.kyl.entity.AccreditationRecord;
import com.kyl.entity.RescissionContract;
import com.kyl.vo.retreat.RetreatBillVo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author WanJl
 */
@Data
@ApiModel(value = "退住DTO", description = "退住数据传输对象")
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
    @ApiModelProperty(value = "退住编码")
    private String code;

    /**
     * 操作人id
     */
    /**
     * 退住编码
     */
    @ApiModelProperty(value = "操作人id")
    private String assigneeId;

    /**
     * 账单相关
     */
    private RetreatBillVo retreatBillVo;

    /**
     * 退住账单数据
     */
    @ApiModelProperty(value = "退住账单数据")
    private String billJson;

    /**
     * 任务ID
     */
    @ApiModelProperty(value = "任务ID")
    private String taskId;
}
