package com.kyl.vo;

import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class NursingElderVo extends BaseVo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "护理员id")
    private Long nursingId;

    @Schema(description = "老人id")
    private Long elderId;
}