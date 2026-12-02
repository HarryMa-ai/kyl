package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

/**
 * 用户表
 */
@Data
@NoArgsConstructor
public class UserDto extends BaseDto {

    @Schema(description = "用户账号")
    private String username;

    @Schema(description = "是否启用（0:启用，1:禁用）")
    private String dataState;

    @Schema(description = "用户邮箱")
    private String email;

    @Schema(description = "用户昵称")
    private String nickName;

    @Schema(description = "用户职位")
    private String post;

    @Schema(description = "用户部门")
    private String dept;

    @Schema(description = "真实姓名")
    private String realName;

    @Schema(description = "手机号码")
    private String mobile;

    @Schema(description = "用户性别（0男 1女 2未知）")
    private String sex;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "选中节点")
    private String[] checkedIds;

    @Schema(description = "查询用户：用户角色Ids")
    private Set<String>  roleVoIds;

    @Schema(description = "部门编号【当前】")
    private String deptNo;

    @Schema(description = "职位编号【当前】")
    private String postNo;

    @Schema(description = "角色Id【当前】")
    private Long roleId;

    @Builder
    public UserDto(String username, String dataState, String email, String nickName, String post, String dept, String realName, String mobile, String sex, String remark, String[] checkedIds, Set<String> roleVoIds, String deptNo, String postNo, Long roleId) {
        this.username = username;
        this.dataState = dataState;
        this.email = email;
        this.nickName = nickName;
        this.post = post;
        this.dept = dept;
        this.realName = realName;
        this.mobile = mobile;
        this.sex = sex;
        this.remark = remark;
        this.checkedIds = checkedIds;
        this.roleVoIds = roleVoIds;
        this.deptNo = deptNo;
        this.postNo = postNo;
        this.roleId = roleId;
    }
}
