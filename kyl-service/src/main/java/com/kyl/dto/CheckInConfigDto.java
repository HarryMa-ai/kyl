package com.kyl.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Schema(description = "前端传入的参数对象")
public class CheckInConfigDto extends BaseDto {

    @Schema(description = "老人ID")
    private Long elderId;

    @Schema(description = "入住开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime checkInStartTime;

    @Schema(description = "入住结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime checkInEndTime;

    @Schema(description = "护理等级ID")
    private Long nursingLevelId;

    @Schema(description = "入住申请id")
    private Long checkInId;

    @Schema(description = "床位Id")
    private Long bedId;

    @Schema(description = "费用开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime costStartTime;

    @Schema(description = "费用结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime costEndTime;

    @Schema(description = "押金金额")
    private BigDecimal depositAmount;

    @Schema(description = "护理费用")
    private BigDecimal nursingCost;

    @Schema(description = "床位费用")
    private BigDecimal bedCost;

    private BigDecimal otherCost = new BigDecimal(0); //其他费用

    @Schema(description = "医保支付")
    private BigDecimal medicalInsurancePayment = new BigDecimal(0);

    @Schema(description = "政府补贴")
    private BigDecimal governmentSubsidy = new BigDecimal(0);

    /**
     * 任务ID
     */
    @Schema(description = "任务ID")
    private String taskId;

    @Schema(description = "房间ID")
    private Long roomId; // 房间ID

    @Schema(description = "楼层id")
    private Long floorId;

    @Schema(description = "楼层名称")
    private String floorName;

    @Schema(description = "房间编号")
    private String code;



}
