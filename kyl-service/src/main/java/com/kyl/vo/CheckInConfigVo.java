package com.kyl.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Schema(description = "入住配置信息")
public class CheckInConfigVo extends BaseVo {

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

    @Schema(description = "床位号")
    private String bedNo;

    @Schema(description = "费用开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime costStartTime;

    @Schema(description = "费用结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime costEndTime;

    @Schema(description = "入住开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String checkInStartTimeStr;

    @Schema(description = "入住结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String checkInEndTimeStr;

    @Schema(description = "费用开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String costStartTimeStr;

    @Schema(description = "费用结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String costEndTimeStr;

    @Schema(description = "押金金额")
    private BigDecimal depositAmount;

    @Schema(description = "护理费用")
    private BigDecimal nursingCost;

    @Schema(description = "床位费用")
    private BigDecimal bedCost;

    private BigDecimal otherCost; //其他费用

    @Schema(description = "医保支付")
    private BigDecimal medicalInsurancePayment;

    @Schema(description = "政府补贴")
    private BigDecimal governmentSubsidy;

    /**
     * 每月应付
     */
    @Schema(description = "每月应付")
    private BigDecimal monthCost;

    /**
     * 小计1
     */
    @Schema(description = "小计1")
    private BigDecimal add1;

    /**
     * 小计2
     */
    @Schema(description = "小计2")
    private BigDecimal add2;

    @Schema(description = "房间ID")
    private Long roomId; // 房间ID

    @Schema(description = "楼层id")
    private Long floorId;

    @Schema(description = "床位Id")
    private Long bedId;

    @Schema(description = "楼层名称")
    private String floorName;

    @Schema(description = "房间编号")
    private String code;

}
