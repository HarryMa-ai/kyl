package com.kyl.entity;

import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Schema(description = "对应数据库中护理员老人表关联表结构")
@AllArgsConstructor
@NoArgsConstructor
public class NursingElder extends BaseEntity {

    /**
     *  护理员ID
     */
    @Schema(description = "护理员ID")
    private Long nursingId;

    /**
     * 老人ID
     */
    @Schema(description = "老人ID")
    private Long elderId;
}