package com.kyl.dto;

import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author WanJl
 */
@Data
@Schema(description = "退住请求数据传输对象")
public class RetreatReqDto extends BaseEntity {

    /**
     * 退住编码
     */
    @Schema(description = "退住编码")
    private String retreatCode;
    /**
     * 老人姓名
     */
    @Schema(description = "老人姓名")
    private String name;
    /**
     * 身份证号
     */
    @Schema(description = "身份证号")
    private String idCardNo;
    /**
     * 开始时间
     */
    @Schema(description = "开始时间")
    private LocalDateTime startTime;
    /**
     * 结束时间
     */
    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    /**
     * 当前页
     */
    @Schema(description = "当前页")
    private Integer pageNum;

    /**
     * 每页条数
     */
    @Schema(description = "每页条数")
    private Integer pageSize;
}
