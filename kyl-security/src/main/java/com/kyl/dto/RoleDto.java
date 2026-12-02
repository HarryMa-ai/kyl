package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 角色表
 */
@Data
@NoArgsConstructor
public class RoleDto extends BaseDto {

    @Schema(description = "角色名称")
    private String roleName;

    @Schema(description = "角色标识")
    private String label;

    @Schema(description = "排序")
    private Integer sortNo;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "人员查询部门：当前人员Id")
    private String userId;

    @Schema(description = "数据范围（0自定义  1本人 2本部门及以下 3本部门 4全部）")
    private String dataScope;

    @Schema(description = "是否启用（0:启用，1:禁用）")
    private String dataState;

    @Schema(description = "TREE结构：选中资源No")
    private String[] checkedResourceNos;

    @Schema(description = "TREE结构：选中部门No")
    private String[] checkedDeptNos;

    @Builder
    public RoleDto(String roleName, String label, Integer sortNo, String remark, String userId, String dataScope, String dataState, String[] checkedResourceNos, String[] checkedDeptNos) {
        this.roleName = roleName;
        this.label = label;
        this.sortNo = sortNo;
        this.remark = remark;
        this.userId = userId;
        this.dataScope = dataScope;
        this.dataState = dataState;
        this.checkedResourceNos = checkedResourceNos;
        this.checkedDeptNos = checkedDeptNos;
    }
}
