package com.kyl.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
* @author WanJl
*/
@Data
@ApiModel(value = "申请实体类", description="对应数据库中申请表结构")
public class Applications implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键")
    private Long id;

    /**
     * 申请人
     */
    @ApiModelProperty(value = "申请人")
    private String applicat;

    /**
     * 申请人id
     */
    @ApiModelProperty(value = "申请人id")
    private Long applicatId;

    /**
     * 申请时间
     */
    @ApiModelProperty(value = "申请时间")
    private LocalDateTime applicationTime;

    /**
     * 编码
     */
    @ApiModelProperty(value = "编码")
    private String code;

    /**
     * 完成时间
     */
    @ApiModelProperty(value = "完成时间")
    private LocalDateTime finishTime;

    /**
     * 状态（1：申请中，2:已完成，3:已关闭）
     */
    @ApiModelProperty(value = "状态（1：申请中，2:已完成，3:已关闭）")
    private Integer status;

    /**
     * 标题
     */
    @ApiModelProperty(value = "标题")
    private String title;

    /**
     * 类型（1：退住，2：请假，3：入住）
     */
    @ApiModelProperty(value = "类型（1：退住，2：请假，3：入住）")
    private Integer type;

}


