
package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * 用户信息DTO
 */
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
@ApiModel(value = "用户信息Dto", description = "前端传入的参数对象")
public class MemberDto extends BaseDto {
    /**
     * 认证id
     */
    @ApiModelProperty(value = "认证id")
    private String authId;
    /**
     * 身份证号
     */
    @ApiModelProperty(value = "身份证号")
    private String idCardNo;
    /**
     * 身份证号是否认证 1认证
     */
    @ApiModelProperty(value = "身份证号是否认证 1认证")
    private Integer idCardNoVerify;
    /**
     * 手机号
     */
    @ApiModelProperty(value = "手机号")
    private String phone;
    /**
     * 姓名
     */
    @ApiModelProperty(value = "姓名")
    private String name;

    @ApiModelProperty(value = "头像")
    private String avatar;

    @ApiModelProperty(value = "openId")
    private String openId;

    /**
     * 性别
     */
    @ApiModelProperty(value = "性别")
    private Integer sex;

    /**
     * 生日
     */
    @ApiModelProperty(value = "生日")
    private String birthday;
}


