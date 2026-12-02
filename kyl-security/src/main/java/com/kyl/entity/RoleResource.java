package com.kyl.entity;

import com.kyl.base.BaseEntity;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 角色-资源关联实体
 * 映射表: sys_role_resource
 */
@Data
@NoArgsConstructor
public class RoleResource extends BaseEntity {

    /**
     * 角色ID
     */
    private Long roleId;

    /**
     * 资源编号
     */
    private String resourceNo;

    @Builder
    public RoleResource(Long roleId, String resourceNo) {
        this.roleId = roleId;
        this.resourceNo = resourceNo;
    }
}
