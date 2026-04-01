package com.kyl.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class UserRoleVO {
    @ApiModelProperty(value = "用户id")
    private Long userId;
    @ApiModelProperty(value = "用户名称")
    private String userName;
    @ApiModelProperty(value = "角色名称")
    private String roleName;
}
