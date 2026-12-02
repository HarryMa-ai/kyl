package com.kyl.entity;

import com.kyl.base.BaseEntity;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 角色-部门关联实体
 * 映射表: sys_role_dept
 */
@Data
@NoArgsConstructor
public class RoleDept extends BaseEntity {

    /**
     * 角色ID
     */
    private Long roleId;

    /**
     * 部门编号
     */
    private String deptNo;

    @Builder
    public RoleDept(Long roleId, String deptNo) {
        this.roleId = roleId;
        this.deptNo = deptNo;
    }
}
