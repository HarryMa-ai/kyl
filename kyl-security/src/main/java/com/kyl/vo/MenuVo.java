package com.kyl.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title MenuVo
 * @description 动态菜单Vo对象
 * @create 2026/1/27
 */
@Data
@NoArgsConstructor
public class MenuVo implements Serializable {

    // 设定路由的名字，一定要填写不然使用<keep-alive>时会出现各种问题
    @Schema(description = "路由名字")
    private  String name;

    @Schema(description = "请求路径")
    private String path;

    @Schema(description = "模块跳转目标")
    private String component;

    @Schema(description = "高亮子菜单")
    private String redirect;

    // 当设置 true 的时候该路由不会在侧边栏出现 如401，login等页面，或者如一些编辑页面/edit/1
    @Schema(description = "是否显示")
    private Boolean hidden;

    @Schema(description = "子菜单")
    private List<MenuVo> children;

    @Schema(description = "资源类型：s平台 c目录 m菜单 r按钮")
    private String resourceType;

    @Schema(description = "meta属性")
    private MenuMetaVo meta;

    @Builder
    public MenuVo(String name, String path, String component, String redirect, Boolean hidden, List<MenuVo> children, String resourceType, MenuMetaVo meta) {
        this.name = name;
        this.path = path;
        this.component = component;
        this.redirect = redirect;
        this.hidden = hidden;
        this.children = children;
        this.resourceType = resourceType;
        this.meta = meta;
    }
}