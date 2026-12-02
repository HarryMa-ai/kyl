package com.kyl.vo.retreat;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 老人实体类
 */
@Data
@Schema(description = "老人实体类")
public class ElderVo extends BaseVo {

    /**
     * 姓名
     */
    @Schema(description = "姓名")
    private String name;

    /**
     * 头像
     */
    @Schema(description = "头像")
    private String image;

    /**
     * 状态
     */
    @Schema(description = "状态")
    private Integer status;

    /**
     * 身份证号
     */
    @Schema(description = "身份证号")
    private String idCardNo;

    /**
     * 手机号
     */
    @Schema(description = "手机号")
    private String phone;

    /**
     * 欠费金额
     */
    @Schema(description = "欠费金额")
    private BigDecimal arrearsAmount;

    /**
     * 支付截止时间
     */
    @Schema(description = "支付截止时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime paymentDeadline;
}


