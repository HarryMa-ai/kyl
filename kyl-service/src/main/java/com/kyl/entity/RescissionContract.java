package com.kyl.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
* <p>
* rescission_contract 实体类
* </p>
*
* @author WanJl
*/
@Data
@Schema(description = "对应数据库中解除协议表结构")
public class RescissionContract extends BaseEntity implements Serializable  {
    private static final long serialVersionUID = 1L;


    /**
    * 协议URL
    */
    @Schema(description = "协议URL")
    private String contractUrl;

    /**
     * 解除合同名称
     */
    @Schema(description = "解除合同名称")
    private String rescissionContractName;


    /**
     * 解除合同日期
     */
    @Schema(description = "解除合同日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime relieveTime;

    /**
     * 提交人
     */
    @Schema(description = "提交人")
    private String commitor;
    
}
