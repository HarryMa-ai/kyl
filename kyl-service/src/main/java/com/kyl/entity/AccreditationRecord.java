package com.kyl.entity;

import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author WanJl
 */
@Data
@Schema(description = "对应数据库中审批记录实体类表结构")
public class AccreditationRecord extends BaseEntity {

    private Long id;

    /**
     * 审批意见
     */
    @Schema(description = "审批意见")
    private String opinion;
    /**
     * 审批类型
     * 1:退住
     * 2:请假
     * 3:入住
     */
    @Schema(description = "审批类型")
    private Integer type;
    /**
     * 审批人id
     */
    @Schema(description = "审批人id")
    private Long approverId;
    /**
     * 审批人
     */
    @Schema(description = "审批人")
    private String approverName;

    /**
     * 审批人角色
     */
    @Schema(description = "审批人角色")
    private String approverNameRole;

    /**
     * 业务id
     */
    @Schema(description = "业务id")
    private Long bussniessId;
    /**
     * 当前审核步骤
     */
    @Schema(description = "当前审核步骤")
    private String currentStep;

    /**
     * 下一个审核步骤
     */
    @Schema(description = "当前审核步骤")
    private String nextStep;

    /**
     * 审核状态
     * 1:通过
     * 2:拒绝
     * 3:驳回
     * 4:撤回
     * 5:撤销
     */
    @Schema(description = "审核状态(1:通过,2:拒绝,3:驳回,4:撤回,5:撤销)")
    private Integer auditStatus;

    /**
     * 下一个审批人
     */
    @Schema(description = "下一个审批人")
    private String nextApprover;

    /**
     * 下一个审批人id
     */
    @Schema(description = "下一个审批人id")
    private Long nextApproverId;

    /**
     * 下一个审批人角色
     */
    @Schema(description = "下一个审批人")
    private String nextApproverRole;

    /**
     * 审核步骤（序号，从1开始）
     */
    @Schema(description = "审核步骤（序号，从1开始）")
    private Long stepNo;

    /**
     * 处理类型（0:已审批，1：已处理）
     */
    @Schema(description = "处理类型（0:已审批，1：已处理）")
    private Integer handleType;

}
