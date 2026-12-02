package com.kyl.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class VisitVo extends BaseVo {

    @Schema(description = "来访ID")
    private Long id;

    @Schema(description = "来访人")
    private String name;

    @Schema(description = "来访人手机号")
    private String mobile;

    @Schema(description = "时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime time;

    @Schema(description = "探访人")
    private String visitor;

    @Schema(description = "来访类型，0：参观来访，1：探访来访")
    private Integer type;

    @Schema(description = "来访状态，0：待报道，1：已完成，2：取消，3：过期")
    private Integer status;

}
