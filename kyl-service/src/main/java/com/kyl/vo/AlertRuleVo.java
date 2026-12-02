package com.kyl.vo;

import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * Alert规则Vo
 */
@Data
@Schema(description = "警报规则VO")
public class AlertRuleVo extends BaseVo {

    /**
     * 产品ID
     */
    @Schema(description = "产品ID")
    private String productId;

    /**
     * 相关设备
     */
    @Schema(description = "相关设备")
    private String relatedDevice;
    /**
     * 产品ID
     */
    @Schema(description = "产品ID")
    private String productKey;

    /**
     * 产品名称
     */
    @Schema(description = "产品名称")
    private String productName;

    /**
     * 模块ID
     */
    @Schema(description = "模块ID")
    private String moduleId;

    /**
     * 模块名称
     */
    @Schema(description = "模块名称")
    private String moduleName;

    /**
     * 功能名称
     */
    @Schema(description = "功能名称")
    private String functionName;

    /**
     * 功能ID
     */
    @Schema(description = "功能ID")
    private String functionId;

    /**
     * 相关设备
     */
    @Schema(description = "设备ID")
    private String deviceId;

    @Schema(description = "设备名称")
    String deviceName;

    /**
     * 规则名称
     */
    @Schema(description = "规则名称")
    private String alertRuleName;

    /**
     * 统计字段
     */
    @Schema(description = "统计字段")
    private String statisticField;

    /**
     * 操作符
     */
    @Schema(description = "操作符")
    private String operator;

    /**
     * 值
     */
    @Schema(description = "值")
    private Float value;

    /**
     * 持续时间
     */
    @Schema(description = "持续时间")
    private Integer duration;

    /**
     * 数据聚合周期
     */
    @Schema(description = "数据聚合周期")
    private Integer dataAggregationPeriod;

    /**
     * 告警生效周期
     */
    @Schema(description = "告警生效周期")
    private String alertEffectivePeriod;

    /**
     * 告警静默期
     */
    @Schema(description = "告警静默期")
    private Integer alertSilentPeriod;

    /**
     * 状态
     */
    @Schema(description = "状态 0-无效 1-有效")
    private Integer status;

    @Schema(description = "规则")
    private String rules;
}