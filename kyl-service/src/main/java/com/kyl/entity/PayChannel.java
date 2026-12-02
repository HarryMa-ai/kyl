package com.kyl.entity;

import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * <p>
 * 交易渠道表
 * </p>
 *
 * @author WanJL
 * @since 2025-01-25
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "交易渠道表")
public class PayChannel extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "通道名称")
    private String channelName;

    @Schema(description = "通道唯一标记")
    private String channelLabel;

    @Schema(description = "域名")
    private String domain;

    @Schema(description = "商户appid")
    private String appId;

    @Schema(description = "支付公钥")
    private String publicKey;

    @Schema(description = "商户私钥")
    private String merchantPrivateKey;

    @Schema(description = "其他配置")
    private String otherConfig;

    @Schema(description = "AES混淆密钥")
    private String encryptKey;

    @Schema(description = "回调地址")
    private String notifyUrl;

    @Schema(description = "是否有效")
    private String enableFlag;

    @Schema(description = "商户ID【系统内部识别使用】")
    private Long enterpriseId;


}
