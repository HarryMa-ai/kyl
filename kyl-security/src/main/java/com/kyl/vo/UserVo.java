package com.kyl.vo;


import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;

/**
 * @author WanJl
 * @version 1.0
 * @title UserVo
 * @description 用户VO视图对象
 * @create 2026/1/23
 */
@Data
@NoArgsConstructor
public class UserVo extends BaseVo {

    @Schema(description = "用户账号")
    private String username;

    @Schema(description = "密码")
    private String password;

    @Schema(description = "用户类型（0:系统用户,1:客户）")
    private String userType;

    @Schema(description = "用户昵称")
    private String nickName;

    @Schema(description = "用户职位")
    private String post;

    @Schema(description = "用户部门")
    private String dept;

    @Schema(description = "用户邮箱")
    private String email;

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

    @Schema(description = "三方openId")
    private String openId;

    @Schema(description = "查询用户：用户角色Ids")
    private Set<String> roleVoIds;

    @Schema(description = "构建令牌：用户角色标识")
    private Set<String> roleLabels;

    @Schema(description = "角色列表")
    private List<RoleVo> roleList;

    @Schema(description = "构建令牌：用户权限路径")
    private Set<String> resourceRequestPaths;

    @Schema(description = "部门编号【当前】")
    private String deptNo;

    @Schema(description = "职位编号【当前】")
    private String postNo;

    @Schema(description = "角色Id【当前】")
    private Long roleId;

    @Schema(description = "用户令牌")
    private String userToken;

    private String dataState;

    private String avatar;

    @Builder
    public UserVo(Long id, String dataState,String avatar, String username, String password, String userType, String nickName, String post, String dept, String email, String realName, String mobile, String sex, String remark, String[] checkedIds, String openId, Set<String> roleVoIds, Set<String> roleLabels, List<RoleVo> roleList, Set<String> resourceRequestPaths, String deptNo, String postNo, Long roleId, String userToken, String dataState1) {
        super(id, dataState);
        this.username = username;
        this.password = password;
        this.userType = userType;
        this.nickName = nickName;
        this.post = post;
        this.dept = dept;
        this.email = email;
        this.realName = realName;
        this.mobile = mobile;
        this.sex = sex;
        this.remark = remark;
        this.checkedIds = checkedIds;
        this.openId = openId;
        this.roleVoIds = roleVoIds;
        this.roleLabels = roleLabels;
        this.roleList = roleList;
        this.resourceRequestPaths = resourceRequestPaths;
        this.deptNo = deptNo;
        this.postNo = postNo;
        this.roleId = roleId;
        this.userToken = userToken;
        this.dataState = dataState1;
        this.avatar = avatar;
    }
}
