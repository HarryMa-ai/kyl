package com.kyl.dto;

import com.kyl.base.BaseDto;
import com.kyl.vo.DeptVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author WanJl
 */
@Data
@NoArgsConstructor
public class PostDto extends BaseDto {

    @Schema(description = "部门编号")
    private String deptNo;

    @Schema(description = "岗位编码：父部门编号+001【3位】")
    private String postNo;

    @Schema(description = "岗位名称")
    private String postName;

    @Schema(description = "显示顺序")
    private Integer sortNo;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "职位对应部门")
    private DeptVo deptVo;

    @Schema(description = "是否启用(0:启用,1:禁用)")
    private String dataState;

    @Builder
    public PostDto(String deptNo, String postNo, String postName, Integer sortNo, String remark, DeptVo deptVo, String dataState) {
        this.deptNo = deptNo;
        this.postNo = postNo;
        this.postName = postName;
        this.sortNo = sortNo;
        this.remark = remark;
        this.deptVo = deptVo;
        this.dataState = dataState;
    }
}
