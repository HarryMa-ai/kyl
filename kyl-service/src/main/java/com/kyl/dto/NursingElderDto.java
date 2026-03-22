package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(value = "护理人员关联老人Dto", description = "前端传入的参数对象")
public class NursingElderDto extends BaseDto {
    @ApiModelProperty(value = "主键")
    private Long id;

    @ApiModelProperty(value = "护理人员id")
    private List<Long> nursingIds;

    @ApiModelProperty(value = "老人id")
    private Long elderId;
}