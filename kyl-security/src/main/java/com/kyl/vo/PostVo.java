package com.kyl.vo;

import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 岗位表
 */
@Data
@NoArgsConstructor
public class PostVo extends BaseVo {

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

    @Schema(description = "列表选择：选中职位Ids")
    private String[] checkedIds;

    @Schema(description = "职位对应部门")
    private DeptVo deptVo;

    @Builder
    public PostVo(Long id, String dataState, String deptNo, String postNo, String postName, Integer sortNo, String remark, String[] checkedIds, DeptVo deptVo) {
        super(id, dataState);
        this.deptNo = deptNo;
        this.postNo = postNo;
        this.postName = postName;
        this.sortNo = sortNo;
        this.remark = remark;
        this.checkedIds = checkedIds;
        this.deptVo = deptVo;
    }
}
