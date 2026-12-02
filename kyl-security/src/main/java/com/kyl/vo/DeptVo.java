package com.kyl.vo;


import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 部门表
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "部门表")
public class DeptVo extends BaseVo {

    @Schema(description = "父部门编号")
    private String parentDeptNo;
    @Schema(description = "部门编号")
    private String deptNo;
    @Schema(description = "部门名称")
    private String deptName;
    @Schema(description = "排序")
    private Integer sortNo;
    @Schema(description = "负责人Id")
    private Long leaderId;
    @Schema(description = "负责人姓名")
    private String leaderName;
    @Schema(description = "角色查询部门：部门对应角色id")
    private String roleId;
    @Schema(description = "层级")
    private Integer level = 4;
    @Schema(description = "部门描述")
    private String remark;

    @Builder
    public DeptVo(Long id, String dataState, String parentDeptNo, String deptNo, String deptName, Integer sortNo, Long leaderId, String leaderName, String roleId, Integer level) {
        super(id, dataState);
        this.parentDeptNo = parentDeptNo;
        this.deptNo = deptNo;
        this.deptName = deptName;
        this.sortNo = sortNo;
        this.leaderId = leaderId;
        this.leaderName = leaderName;
        this.roleId = roleId;
        this.level = level;
    }
}
