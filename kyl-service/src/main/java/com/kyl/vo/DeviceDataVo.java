package com.kyl.vo;

import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DeviceDataVo extends BaseVo {

    /**
     * 设备名称
     */
    @Schema(description = "设备名称")
    private String deviceName;

    /**
     * 备注名称
     */
    @Schema(description = "备注名称")
    private String noteName;

    /**
     * 产品ID
     */
    @Schema(description = "产品ID")
    private String productId;

    /**
     * 产品名称
     */
    @Schema(description = "产品名称")
    private String productName;

    /**
     * 功能名称
     */
    @Schema(description = "功能名称")
    private String functionName;

    /**
     * 访问位置
     */
    @Schema(description = "访问位置")
    private String accessLocation;

    /**
     * 数据值
     */
    @Schema(description = "数据值")
    private String dataValue;

    /**
     * 报警时间
     */
    @Schema(description = "报警时间")
    private LocalDateTime alarmTime;

    /**
     * 处理结果
     */
    @Schema(description = "处理结果")
    private String processingResult;

    /**
     * 处理者
     */
    @Schema(description = "处理者")
    private String processor;

    /**
     * 处理时间
     */
    @Schema(description = "处理时间")
    private LocalDateTime processingTime;

    @Schema(description = "状态：0-无效 1-有效 ")
    private Integer status;

    @Schema(description = "日期")
    private String data;
}