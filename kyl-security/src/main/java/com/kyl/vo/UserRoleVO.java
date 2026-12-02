package com.kyl.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class UserRoleVO {
    @Schema(description = "用户id")
    private Long userId;
    @Schema(description = "用户名称")
    private String userName;
    @Schema(description = "角色名称")
    private String roleName;
}
