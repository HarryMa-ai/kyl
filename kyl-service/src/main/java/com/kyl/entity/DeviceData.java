package com.kyl.entity;

import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@Data
@Schema(description = "对应数据库中设备数据表结构")
public class DeviceData extends BaseEntity {

    /**
     * 接入位置
     */
    @Schema(description = "接入位置")
    private String accessLocation;

    /**
     * 报警时间
     */
    @Schema(description = "报警时间")
    private LocalDateTime alarmTime;

    /**
     * 数据值
     */
    @Schema(description = "数据值")
    private String dataValue;

    /**
     * 设备名称
     */
    @Schema(description = "设备名称")
    private String deviceName;

    /**
     * 功能名称
     */
    @Schema(description = "功能名称")
    private String functionName;

    /**
     * 设备ID
     */
    @Schema(description = "设备ID")
    private String iotId;

    /**
     * 备注名称
     */
    @Schema(description = "备注名称")
    private String noteName;

    /**
     * 处理结果
     */
    @Schema(description = "处理结果")
    private String processingResult;

    /**
     * 处理时间
     */
    @Schema(description = "处理时间")
    private LocalDateTime processingTime;

    /**
     * 处理人
     */
    @Schema(description = "处理人")
    private String processor;

    /**
     * 所属产品的key
     */
    @Schema(description = "所属产品的key")
    private String productId;

    /**
     * 产品名称
     */
    @Schema(description = "产品名称")
    private String productName;

    /**
     * 状态 0 正常 1 异常 2待处理 3已处理
     */
    @Schema(description = "状态 0 正常 1 异常 2待处理 3已处理")
    private String status;


}