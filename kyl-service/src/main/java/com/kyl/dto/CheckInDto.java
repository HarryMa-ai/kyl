package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author WanJl
 */
@Data
@Schema(description = "前端传入的参数对象")
public class CheckInDto extends BaseDto {

    @Schema(description = "保存1 提交2")
    private Integer save;

    @Schema(description = "老人")
    private ElderDto elderDto;

    /**
     * 其他申请信息
     */
    @Schema(description = "其他信息")
    private String otherApplyInfo;

    /**
     * 健康评估信息
     */
    @Schema(description = "健康评估信息")
    private String reviewInfo;

    /**
     * 能力评估
     */
    @Schema(description = "能力评估")
    private String reviewInfo1;
    /**
     * 评估报告
     */
    @Schema(description = "评估信息")
    private String reviewInfo2;

    /**
     * 入住时间
     */
    @Schema(description = "入住时间")
    private LocalDateTime checkInTime;

    /**
     * 家属信息
     */
    @Schema(description = "家属信息")
    private List<MemberElderDto> memberElderDtos;

    /**
     * 一寸照片
     */
    @Schema(description = "一寸照片")
    private String url1;

    /**
     * 身份证人像面
     */
    @Schema(description = "身份证人像面")
    private String url2;

    /**
     * 身份证国徽面
     */
    @Schema(description = "身份证国徽面")
    private String url3;


    /**
     * 任务ID
     */
    @Schema(description = "任务ID")
    private String taskId;




}
