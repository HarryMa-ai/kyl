package com.kyl.entity;

import com.kyl.base.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 老人实体类
 */
@Data
@ApiModel(value = "老人实体类", description = "对应数据库中老人表结构")
public class Elder extends BaseEntity {

    /**
     * 姓名
     */
    @ApiModelProperty("姓名")
    private String name;

    /**
     * 头像
     */
    @ApiModelProperty("头像")
    private String image;

    /**
     * 状态（0：禁用，1:启用  2:请假 3:退住中 4入住中 5已退住）
     */
    @ApiModelProperty("状态（0：禁用，1:启用  2:请假 3:退住中 4入住中 5已退住）")
    private Integer status;

    /**
     * 身份证号
     */
    @ApiModelProperty("身份证号")
    private String idCardNo;

    /**
     * 手机号
     */
    @ApiModelProperty("手机号")
    private String phone;

    @ApiModelProperty(value = "年龄")
    private String age;

    @ApiModelProperty(value = "性别")
    private String sex;

    /**
     * 床位编号
     */
    @ApiModelProperty("床位编号")
    private String bedNumber;

    /**
     * 床位ID
     */
    @ApiModelProperty("床位ID")
    private Long bedId;


}

