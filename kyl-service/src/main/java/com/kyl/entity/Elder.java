package com.kyl.entity;

import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 老人实体类
 */
@Data
@Schema(description = "对应数据库中老人表结构")
public class Elder extends BaseEntity {

    /**
     * 姓名
     */
    @Schema(description = "姓名")
    private String name;

    /**
     * 头像
     */
    @Schema(description = "头像")
    private String image;

    /**
     * 状态（0：禁用，1:启用  2:请假 3:退住中 4入住中 5已退住）
     */
    @Schema(description = "状态（0：禁用，1:启用  2:请假 3:退住中 4入住中 5已退住）")
    private Integer status;

    /**
     * 身份证号
     */
    @Schema(description = "身份证号")
    private String idCardNo;

    /**
     * 手机号
     */
    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "年龄")
    private String age;

    @Schema(description = "性别")
    private String sex;

    /**
     * 床位编号
     */
    @Schema(description = "床位编号")
    private String bedNumber;

    /**
     * 床位ID
     */
    @Schema(description = "床位ID")
    private Long bedId;


}

