package com.kyl.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReservationVo extends BaseVo {

    @Schema(description = "预约人")
    private String name;

    @Schema(description = "预约人手机号")
    private String mobile;

    @Schema(description = "预约时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime time;

    @Schema(description = "探访人")
    private String visitor;

    @Schema(description = "预约类型，0：参观预约，1：探访预约")
    private Integer type;

    @Schema(description = "预约状态，0：待报道，1：已完成，2：取消，3：过期")
    private Integer status;
}
