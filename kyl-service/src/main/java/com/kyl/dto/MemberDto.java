
package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 用户信息DTO
 */
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Schema(description = "前端传入的参数对象")
public class MemberDto extends BaseDto {
    /**
     * 认证id
     */
    @Schema(description = "认证id")
    private String authId;
    /**
     * 身份证号
     */
    @Schema(description = "身份证号")
    private String idCardNo;
    /**
     * 身份证号是否认证 1认证
     */
    @Schema(description = "身份证号是否认证 1认证")
    private Integer idCardNoVerify;
    /**
     * 手机号
     */
    @Schema(description = "手机号")
    private String phone;
    /**
     * 姓名
     */
    @Schema(description = "姓名")
    private String name;

    @Schema(description = "头像")
    private String avatar;

    @Schema(description = "openId")
    private String openId;

    /**
     * 性别
     */
    @Schema(description = "性别")
    private Integer sex;

    /**
     * 生日
     */
    @Schema(description = "生日")
    private String birthday;
}


