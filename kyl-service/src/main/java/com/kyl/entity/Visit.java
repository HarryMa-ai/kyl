package com.kyl.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 来访信息
 */
@Data
@Schema(description = "对应数据库中来访信息表结构")
public class Visit extends BaseEntity {

    /**
     * 来访人
     */
    @Schema(description = "来访人")
    private String name;

    /**
     * 来访人手机号
     */
    @Schema(description = "来访人手机号")
    private String mobile;

    /**
     * 来访时间
     */
    @Schema(description = "时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime time;

    /**
     * 探访人
     */
    @Schema(description = "探访人")
    private String visitor;

    /**
     * 来访类型，0：参观来访，1：探访来访
     */
    @Schema(description = "来访类型，0：参观来访，1：探访来访")
    private Integer type;

    /**
     * 来访状态，0：待报道，1：已完成，2：取消，3：过期
     */
    @Schema(description = "来访状态，0：待报道，1：已完成，2：取消，3：过期")
    private Integer status;
}
