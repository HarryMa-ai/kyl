package com.kyl.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 资源树结构体
 */
@Data
@NoArgsConstructor
public class TreeItemVo implements Serializable {

    @Schema(description = "节点ID")
    public String id;

    @Schema(description = "显示内容")
    public String label;

    @Schema(description = "子节点列表")
    public List<TreeItemVo> children = new ArrayList<>();

    @Builder
    public TreeItemVo(String id, String label, List<TreeItemVo> children) {
        this.id = id;
        this.label = label;
        this.children = children;
    }
}
