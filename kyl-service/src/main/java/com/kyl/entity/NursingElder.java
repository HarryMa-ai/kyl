package com.kyl.entity;

import com.kyl.base.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@ApiModel(value = "护理员老人关联表实体类", description = "对应数据库中护理员老人表关联表结构")
@AllArgsConstructor
@NoArgsConstructor
public class NursingElder extends BaseEntity {

    /**
     *  护理员ID
     */
    @ApiModelProperty(value = "护理员ID")
    private Long nursingId;

    /**
     * 老人ID
     */
    @ApiModelProperty(value = "老人ID")
    private Long elderId;
}