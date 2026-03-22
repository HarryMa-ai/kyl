package com.kyl.vo;

import com.kyl.entity.Applications;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author WanJl
 */
@Data
@ApiModel(value = "申请VO", description = "申请VO")
public class ApplicationsVo extends Applications {

    /**
     * 单据流程状态
     */
    @ApiModelProperty(value = "单据流程状态")
    private Integer flowStatus;
}
