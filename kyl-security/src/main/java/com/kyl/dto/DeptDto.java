package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Objects;

/**
 * @author WanJl
 */
@Data
@NoArgsConstructor
public class DeptDto extends BaseDto {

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

    @Schema(description = "是否启用（0:启用，1:禁用）")
    private String dataState;

    @Schema(description = "层级")
    private Integer level = 4;

    @Builder
    public DeptDto(String parentDeptNo, String deptNo, String deptName, Integer sortNo, Long leaderId, String dataState, Integer level) {
        this.parentDeptNo = parentDeptNo;
        this.deptNo = deptNo;
        this.deptName = deptName;
        this.sortNo = sortNo;
        this.leaderId = leaderId;
        this.dataState = dataState;
        this.level = level;
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(super.hashCode(), getParentDeptNo(), getDeptNo(), getDeptName(), getDataState(), getLeaderId());
        return result;
    }
}
