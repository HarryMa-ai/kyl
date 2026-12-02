package com.kyl.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
* @author WanJl
*/
@Data
@Schema(description = "对应数据库中申请表结构")
public class Applications implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @Schema(description = "主键")
    private Long id;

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
     * 申请时间
     */
    @Schema(description = "申请时间")
    private LocalDateTime applicationTime;

    /**
     * 编码
     */
    @Schema(description = "编码")
    private String code;

    /**
     * 完成时间
     */
    @Schema(description = "完成时间")
    private LocalDateTime finishTime;

    /**
     * 状态（1：申请中，2:已完成，3:已关闭）
     */
    @Schema(description = "状态（1：申请中，2:已完成，3:已关闭）")
    private Integer status;

    /**
     * 标题
     */
    @Schema(description = "标题")
    private String title;

    /**
     * 类型（1：退住，2：请假，3：入住）
     */
    @Schema(description = "类型（1：退住，2：请假，3：入住）")
    private Integer type;

}


