package com.kyl.vo;


import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author WanJl
 * @version 1.0
 * @title RoleVo
 * @description 角色VO视图对象
 * @create 2026/1/23
 */
@Data
@NoArgsConstructor
public class RoleVo extends BaseVo {

    @Schema(description = "角色名称")
    private String roleName;

    @Schema(description = "角色标识")
    private String label;

    @Schema(description = "排序")
    private Integer sortNo;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "列表选择：选中角色Ids")
    private String[] checkedIds;

    @Schema(description = "TREE结构：选中资源No")
    private String[] checkedResourceNos;

    @Schema(description = "TREE结构：选中部门No")
    private String[] checkedDeptNos;

    @Schema(description = "人员查询部门：当前人员Id")
    private String userId;

    @Schema(description = "数据范围（0自定义  1本人 2本部门及以下 3本部门 4全部）")
    private String dataScope;

    private String dataState;

    @Builder
    public RoleVo(Long id, String dataState, String roleName, String label, Integer sortNo, String remark, String[] checkedIds, String[] checkedResourceNos, String[] checkedDeptNos, String userId, String dataScope, String dataState1) {
        super(id, dataState);
        this.roleName = roleName;
        this.label = label;
        this.sortNo = sortNo;
        this.remark = remark;
        this.checkedIds = checkedIds;
        this.checkedResourceNos = checkedResourceNos;
        this.checkedDeptNos = checkedDeptNos;
        this.userId = userId;
        this.dataScope = dataScope;
        this.dataState = dataState1;
    }
}

