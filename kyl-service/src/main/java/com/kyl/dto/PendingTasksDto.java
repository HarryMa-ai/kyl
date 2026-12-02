package com.kyl.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author WanJl
 */
@Data
@Schema(description = "前端传入的参数对象")
public class PendingTasksDto {

    /**
     * 申请单号
     */
    @Schema(description = "申请单号")
    private String code;
    /**
     * 申请人
     */
    @Schema(description = "申请人")
    private String applicat;
    /**
     * 申请人id
     */
    @Schema(description = "申请人id")
    private Long applicatId;
    /**
     * 单据类别（1：退住，2：请假，3：入住）
     */
    @Schema(description = "单据类别")
    private Integer type;
    /**
     * 状态（1：申请中，2:已完成，3:已关闭）
     */
    @Schema(description = "流程状态")
    private Integer status;

    /**
     * 申请状态
     */
    @Schema(description = "申请状态")
    private Integer applyStatus;

    /**
     * 开始时间
     */
    @Schema(description = "开始时间")
    private Date startTime;
    /**
     * 结束时间
     */
    @Schema(description = "结束时间")
    private Date endTime;

    /**
     * 当前页
     */
    @Schema(description = "当前页")
    private Integer pageNum;

    /**
     * 每页条数
     */
    @Schema(description = "每页条数")
    private Integer pageSize;

    /**
     * 操作人
     */
    @Schema(description = "操作人")
    private Long assigneeId;

    /**
     * 请求类型(0:待办，1:我的申请)
     */
    @Schema(description = "请求类型")
    private Integer reqType;

    /**
     * 是否处理完成
     * 0:未处理
     * 1:已处理
     */
    @Schema(description = "是否处理完成(0:未处理,1:已处理)")
    private Integer isHandle;
}
