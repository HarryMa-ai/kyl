package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 设备数据DTO
 */
@Data
@Schema(description = "前端传入的参数对象")
public class DeviceDataDto extends BaseDto {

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


}