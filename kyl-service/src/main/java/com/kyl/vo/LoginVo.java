package com.kyl.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * LoginVO
 *
 * @author WanJl
 */
@Data
@Schema(description = "登录对象")
@AllArgsConstructor
public class LoginVo {

    @Schema(description = "JWT token")
    private String token;

    @Schema(description = "昵称")
    private String nickName;
}
