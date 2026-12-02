package com.kyl.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.ibatis.type.Alias;

import java.time.LocalDateTime;

/**
 * @author WanJl
 */
@Data
@Schema(description = "对应数据库中退住表结构")
public class Retreat extends BaseEntity {

    /**
     * 主键
     */
    private Long id;

    /**
     * 退住单号
     */
    @Schema(description = "退住单号")
    private String retreatCode;

    /**
     * 退住标题
     */
    @Schema(description = "退住标题")
    private String title;

    /**
     * 老人id
     */
    @Schema(description = "老人id")
    private Long elderId;

    /**
     * 老人姓名姓名
     */
    @Schema(description = "老人姓名")
    private String name;
    /**
     * 身份证号
     */
    @Schema(description = "身份证号")
    private String idCardNo;

    /**
     * 联系方式
     */
    @Schema(description = "联系方式")
    private String phone;
    /**
     * 入住开始时间
     */
    @Schema(description = "入住开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime checkInStartTime;

    /**
     * 入住结束时间
     */
    @Schema(description = "入住结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime checkInEndTime;

    /**
     * 护理等级
     */
    @Schema(description = "护理等级")
    private String nursingLevelName;

    /**
     * 入住床位
     */
    @Schema(description = "入住床位")
    private String bedNo;

    /**
     * 签约合同
     */
    @Schema(description = "签约合同")
    private String contractName;

    /**
     * 合同URL
     */
    @Schema(description = "合同URL")
    private String contractUrl;

    /**
     * 合同编号
     */
    @Schema(description = "合同编号")
    private String contractNo;

    /**
     * 养老顾问
     */
    @Schema(description = "养老顾问")
    private String counselor;

    /**
     * 退住时间
     */
    @Schema(description = "退住时间")
    private LocalDateTime checkOutTime;

    /**
     * 退住原因
     */
    @Schema(description = "退住原因")
    private String reason;
    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remark;
    /**
     * 申请人
     */
    @Schema(description = "申请人")
    private String applicat;

    /**
     * 申请人部门编号
     */
    @Schema(description = "申请人")
    private String deptNo;

    /**
     * 申请人id
     */
    @Schema(description = "申请人id")
    private Long applicatId;
    /**
     * 申请时间
     */
    @Schema(description = "申请时间")
    private LocalDateTime createTime;
    /**
     * 流程状态
     */
    @Schema(description = "流程状态 0:申请退住 1:申请审批 2:解除合同 3:调整账单 4:账单审批 5:退住审批 6:费用算清")
    private Integer flowStatus;
    /**
     * 状态（1：申请中，2:已完成,3:已关闭）
     */
    @Schema(description = "状态")
    private Integer status;

    /**
     * 任务ID
     */
    @Schema(description = "任务ID")
    private String taskId;

    @Schema(description = "护理员名称")
    private String nursingName;

    //状态枚举类
    @Alias("RetreatFolwStatus")
    public enum FlowStatus{
        APPLY(0),
        APPLY_APPROVAL(1),
        RESCISSION_CONTRACT(2),
        RECONCILIATION_BILL(3),
        BILL_APPROVAL(4),
        RETREAT_APPROVAL(5),
        BILL_SETTLEMENT(6);
        Integer code;
        FlowStatus(Integer code){
            this.code = code;
        }
        public Integer getCode(){
            return this.code;
        }
    }

    //状态枚举类
    @Alias("RetreatStatus")
    public enum Status{
        APPLICATION(1),
        FINISHED(2),
        CLOSED(3);
        Integer code;
        Status(Integer code){
            this.code = code;
        }
        public Integer getCode(){
            return this.code;
        }
    }


}
