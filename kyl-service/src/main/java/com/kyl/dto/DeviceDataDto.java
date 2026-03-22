package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 设备数据DTO
 */
@Data
@ApiModel(value = "设备数据Dto", description = "前端传入的参数对象")
public class DeviceDataDto extends BaseDto {

    /**
     * 处理结果
     */
    @ApiModelProperty(value = "处理结果")
    private String processingResult;

    /**
     * 处理者
     */
    @ApiModelProperty(value = "处理者")
    private String processor;

    /**
     * 处理时间
     */
    @ApiModelProperty(value = "处理时间")
    private LocalDateTime processingTime;


}