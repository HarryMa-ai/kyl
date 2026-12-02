package com.kyl.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * C端用户登录
 */
@Data
@Schema(description = "用户登录请求数据传输对象")
public class UserLoginRequestDto {

    @Schema(description = "昵称")
    private String nickName;

    @Schema(description = "登录临时凭证")
    private String code;

    @Schema(description = "手机号临时凭证")
    private String phoneCode;
}
