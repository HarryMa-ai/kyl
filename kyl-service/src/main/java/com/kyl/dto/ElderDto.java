package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 老人实体类
 */
@Data
@Schema(description = "前端传入的参数对象")
public class ElderDto extends BaseDto {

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
     * 状态
     */
    @Schema(description = "状态")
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
}

