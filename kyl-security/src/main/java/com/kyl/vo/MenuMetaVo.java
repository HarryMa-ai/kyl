package com.kyl.vo;


import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title MenuMetaVo
 * @description 动态菜单的meta元数据对象
 * @create 2026/1/27
 */
@Data
@NoArgsConstructor
public class MenuMetaVo implements Serializable {

    @ApiModelProperty(value = "标题")
    private String title;

    @ApiModelProperty(value = "图标")
    private String icon;

    @ApiModelProperty(value = "角色")
    private List<String> roles;

    @Builder
    public MenuMetaVo(String title, String icon, List<String> roles) {
        this.title = title;
        this.icon = icon;
        this.roles = roles;
    }
}