package com.kyl.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author WanJl
 */
@Data
@Schema(description = "我的退住Dto")
public class MyRetreatDto {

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
     * 单据类别
     */
    @Schema(description = "单据类别")
    private Integer type;
    /**
     * 状态
     */
    @Schema(description = "状态")
    private Integer status;
    /**
     * 开始时间
     */
    @Schema(description = "开始时间")
    private LocalDateTime startTime;
    /**
     * 结束时间
     */
    @Schema(description = "结束时间")
    private LocalDateTime endTime;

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
}
