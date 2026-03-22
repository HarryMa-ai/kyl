package com.kyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.kyl.base.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@ApiModel(value = "护理任务实体类", description="对应数据库中护理任务表结构")
@TableName("nursing_task")
public class NursingTask extends BaseEntity {

    /**
     *  护理员ID
     */
    @ApiModelProperty(value = "护理员ID")
    private Long nursingId;

    /**
     * 项目id
     */
    @ApiModelProperty(value = "项目id")
    private Long projectId;

    /**
     * 老人ID
     */
    @ApiModelProperty(value = "老人ID")
    private Long elderId;

    /**
     * 床位编号
     */
    @ApiModelProperty(value = "床位编号")
    private String bedNumber;

    /**
     * 任务类型(2:月度任务  1:订单任务)
     */
    @ApiModelProperty(value = "任务类型(2:月度任务  1:订单任务)")
    private Byte taskType;

    /**
     * 预计服务时间
     */
    @ApiModelProperty(value = "预计服务时间")
    private LocalDateTime estimatedServerTime;

    /**
     * 执行记录
     */
    @ApiModelProperty(value = "执行记录")
    private String mark;

    /**
     * 取消原因
     */
    @ApiModelProperty(value = "取消原因")
    private String cancelReason;

    /**
     * 状态  1待执行 2已执行 3已关闭
     */
    @ApiModelProperty(value = "状态  1待执行 2已执行 3已关闭")
    private Integer status;

    /**
     * 关联单据编号
     */
    @ApiModelProperty(value = "关联单据编号")
    private String relNo;

    /**
     * 执行图片
     */
    @ApiModelProperty(value = "执行图片")
    private String taskImage;




}