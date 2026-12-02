package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "前端传入的参数对象")
public class NursingElderDto extends BaseDto {
    @Schema(description = "主键")
    private Long id;

    @Schema(description = "护理人员id")
    private List<Long> nursingIds;

    @Schema(description = "老人id")
    private Long elderId;
}