package com.kyl.vo;

import com.kyl.entity.Applications;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author WanJl
 */
@Data
@Schema(description = "申请VO")
public class ApplicationsVo extends Applications {

    /**
     * 单据流程状态
     */
    @Schema(description = "单据流程状态")
    private Integer flowStatus;
}
