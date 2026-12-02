-- ============================================
-- KYL RBAC 权限模型初始化脚本
-- ============================================

-- 1. 创建 sys_role_resource 角色-资源关联表
CREATE TABLE IF NOT EXISTS sys_role_resource (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    role_id BIGINT NOT NULL COMMENT '角色ID',
    resource_no VARCHAR(64) NOT NULL COMMENT '资源编号',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    create_by BIGINT,
    update_by BIGINT,
    remark VARCHAR(500)
) COMMENT '角色-资源关联表';

-- 2. 创建 sys_role_dept 角色-部门关联表
CREATE TABLE IF NOT EXISTS sys_role_dept (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    role_id BIGINT NOT NULL COMMENT '角色ID',
    dept_no VARCHAR(64) NOT NULL COMMENT '部门编号',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    create_by BIGINT,
    update_by BIGINT,
    remark VARCHAR(500)
) COMMENT '角色-部门关联表';

-- 3. 给管理员角色分配所有资源权限
-- 查找管理员角色（role_id=1 或 label='admin'）
-- 将所有启用状态的资源分配给管理员
INSERT INTO sys_role_resource (role_id, resource_no, create_time, update_time)
SELECT
    (SELECT id FROM sys_role WHERE label = 'admin' OR id = 1 LIMIT 1) AS role_id,
    r.resource_no,
    NOW(),
    NOW()
FROM sys_resource r
WHERE r.data_state = '0'
  AND NOT EXISTS (
      SELECT 1 FROM sys_role_resource rr
      WHERE rr.role_id = (SELECT id FROM sys_role WHERE label = 'admin' OR id = 1 LIMIT 1)
        AND rr.resource_no = r.resource_no
  );
