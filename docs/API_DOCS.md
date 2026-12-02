# KYL 项目 API 文档

> 自动生成于 2026-05-23 | Spring Boot 多模块项目  
> 基路径: `http://localhost:{port}`

---

## 模块总览

| 模块 | 控制器 | 接口数 |
|------|--------|--------|
| kyl-security | DeptController (`/dept`) | 6 |
| kyl-security | LoginController (`/security`) | 1 |
| kyl-security | PostController (`/post`) | 5 |
| kyl-security | ResourceController (`/resource`) | 4 |
| kyl-security | RoleController (`/role`) | 2 |
| kyl-security | UserController (`/user`) | 6 |
| kyl-web | ApplicationsController (`/applications`) | 1 |
| kyl-web | CheckInController (`/checkIn`) | 5 |
| kyl-web | NursingLevelController (`/nursingLevel`) | 2 |
| kyl-web | PendingTasksController (`/pending_tasks/`) | 1 |

---

## 一、部门管理 - DeptController

**Base URL:** `/dept`

### 1.1 条件查询部门列表

```
POST /dept/list
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| deptNo | body | String | 否 | 部门编号 |
| deptName | body | String | 否 | 部门名称 |
| dataState | body | String | 否 | 状态 (0=启用, 1=禁用) |

**响应:** `ResponseResult<List<DeptVo>>`

---

### 1.2 获取部门树形结构

```
POST /dept/tree
```

无请求参数。

**响应:** `ResponseResult<TreeVo>` — 一级部门为根节点，含子部门递归结构

---

### 1.3 新增部门

```
PUT /dept
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| deptName | body | String | 是 | 部门名称 |
| parentDeptNo | body | String | 否 | 父部门编号 |
| sortNo | body | Integer | 否 | 排序号 |
| dataState | body | String | 否 | 状态 |

**响应:** `ResponseResult<Boolean>`

---

### 1.4 修改部门状态

```
PATCH /dept/is_enable
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| deptNo | body | String | 是 | 部门编号 |
| dataState | body | String | 是 | 状态 (0=启用, 1=禁用) |

**响应:** `ResponseResult<Boolean>`

---

### 1.5 删除部门

```
DELETE /dept/{deptNo}
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| deptNo | path | String | 是 | 部门编号 |

**响应:** `ResponseResult<Boolean>`

---

### 1.6 修改部门信息

```
PATCH /dept
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| deptNo | body | String | 是 | 部门编号 |
| deptName | body | String | 否 | 部门名称 |
| parentDeptNo | body | String | 否 | 父部门编号 |
| sortNo | body | Integer | 否 | 排序号 |

**响应:** `ResponseResult<Boolean>`

---

## 二、登录管理 - LoginController

**Base URL:** `/security`

### 2.1 用户登录

```
POST /security/login
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| username | body | String | 是 | 用户名 |
| password | body | String | 是 | 密码 |

**响应:** `ResponseResult<UserVo>`

---

## 三、岗位管理 - PostController

**Base URL:** `/post`

### 3.1 分页查询岗位列表

```
POST /post/page/{pageNum}/{pageSize}
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| pageNum | path | Integer | 是 | 页码 |
| pageSize | path | Integer | 是 | 每页数量 |
| postNo | body | String | 否 | 岗位编号 |
| postName | body | String | 否 | 岗位名称 |

**响应:** `ResponseResult<PageResponse<PostVo>>`

---

### 3.2 新增岗位

```
PUT /post
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| postName | body | String | 是 | 岗位名称 |
| postNo | body | String | 否 | 岗位编号 |
| deptNo | body | String | 否 | 所属部门编号 |

**响应:** `ResponseResult<Boolean>`

---

### 3.3 修改岗位

```
PATCH /post
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| postNo | body | String | 是 | 岗位编号 |
| postName | body | String | 否 | 岗位名称 |

**响应:** `ResponseResult<Boolean>`

---

### 3.4 删除岗位

```
DELETE /post/{postNo}
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| postNo | path | String | 是 | 岗位编号 |

**响应:** `ResponseResult<Boolean>`

---

### 3.5 根据部门查岗位列表

```
POST /post/list
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| deptNo | body | String | 是 | 部门编号 |

**响应:** `ResponseResult<List<PostVo>>`

---

## 四、资源/权限管理 - ResourceController

**Base URL:** `/resource`

### 4.1 获取菜单列表

```
GET /resource/menus
```

无请求参数。返回当前用户的菜单列表。

**响应:** `ResponseResult<List<MenuVo>>`

---

### 4.2 获取按钮权限

```
GET /resource/myButten
```

无请求参数。返回当前用户的按钮权限列表。

**响应:** `ResponseResult<List<MenuVo>>`

---

### 4.3 条件查询资源列表

```
POST /resource/list
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| parentResourceNo | body | String | 否 | 父资源编号 |
| resourceType | body | String | 否 | 资源类型 |

**响应:** `ResponseResult<List<ResourceVo>>`

---

### 4.4 获取资源树形结构

```
POST /resource/tree
```

无请求参数。

**响应:** `ResponseResult<TreeVo>`

---

## 五、角色管理 - RoleController

**Base URL:** `/role`

### 5.1 初始化角色列表

```
POST /role/init-roles
```

无请求参数。返回所有有效角色。

**响应:** `ResponseResult<List<RoleVo>>`

---

### 5.2 分页查询角色列表

```
POST /role/page/{pageNum}/{pageSize}
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| pageNum | path | Integer | 是 | 页码 |
| pageSize | path | Integer | 是 | 每页数量 |
| roleName | body | String | 否 | 角色名称 |

**响应:** `ResponseResult<PageResponse<RoleVo>>`

---

## 六、用户管理 - UserController

**Base URL:** `/user`

### 6.1 获取当前登录用户

```
GET /user/current-user
```

无请求参数。从线程上下文获取当前用户信息。

**响应:** `ResponseResult<UserVo>`

---

### 6.2 查询全部用户列表

```
POST /user/list
```

无请求参数。

**响应:** `ResponseResult<List<UserVo>>`

---

### 6.3 分页查询用户列表

```
POST /user/page/{pageNum}/{pageSize}
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| pageNum | path | Integer | 是 | 页码 |
| pageSize | path | Integer | 是 | 每页数量 |
| username | body | String | 否 | 用户名 |
| realName | body | String | 否 | 真实姓名 |
| deptNo | body | String | 否 | 部门编号 |

**响应:** `ResponseResult<PageResponse<UserVo>>`

---

### 6.4 新增用户

```
PUT /user
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| username | body | String | 是 | 用户名 |
| password | body | String | 是 | 密码 |
| realName | body | String | 否 | 真实姓名 |
| deptNo | body | String | 否 | 所属部门 |

**响应:** `ResponseResult<Boolean>`

---

### 6.5 修改用户

```
PATCH /user
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| id | body | Long | 是 | 用户ID |
| realName | body | String | 否 | 真实姓名 |
| deptNo | body | String | 否 | 所属部门 |

**响应:** `ResponseResult<Boolean>`

---

### 6.6 删除用户

```
DELETE /user/remove/{id}
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| id | path | Long | 是 | 用户ID |

**响应:** `ResponseResult<Boolean>`

---

## 七、申请管理 - ApplicationsController

**Base URL:** `/applications`

### 7.1 分页查询我的申请

```
POST /applications/selectByPage
```

自动设置当前登录人为申请人。

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| title | body | String | 否 | 申请标题 |
| flowStatus | body | Integer | 否 | 流程状态 |

**响应:** `ResponseResult<PageResponse<PendingTasks>>`

---

## 八、入住管理 - CheckInController

**Base URL:** `/checkIn`

### 8.1 创建入住申请

```
POST /checkIn/create
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| title | body | String | 是 | 申请标题 |
| elderDto | body | Object | 是 | 老人信息 |
| memberElderDtos | body | List | 否 | 家庭成员列表 |
| otherApplyInfo | body | String | 否 | 附加申请信息 |

**响应:** `ResponseResult`

---

### 8.2 查询入住详情

```
GET /checkIn?code={code}&assigneeId={assigneeId}&flowStatus={flowStatus}&taskId={taskId}
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| code | query | String | 是 | 入住编码 |
| assigneeId | query | String | 是 | 处理人ID |
| flowStatus | query | Integer | 是 | 流程状态 |
| taskId | query | String | 否 | 任务ID |

**响应:** `ResponseResult<TasVo>` — 包含入住表单、审批记录、展示逻辑

**流程状态说明:**
- `flowStatus < 0`: 使用数据库实际状态
- 含 `taskId`: 动态判断 `isShow` (0=只展示操作记录, 1=展示详情)

---

### 8.3 入住评估

```
POST /checkIn/
```

护理部组长处理—入住评估环节。完成后流转到"副院长处理-入住审批"。

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| id | body | Long | 是 | 入住单ID |
| taskId | body | String | 是 | 流程任务ID |
| …评估信息 | body | Object | 是 | 健康评估数据 |

**响应:** `ResponseResult`

---

### 8.4 同意审批

```
PUT /checkIn/submit?id={id}&message={message}&taskId={taskId}
```

院长处理—入住审批（同意）。完成后流转到"养老顾问处理-入住配置"。

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| id | query | Long | 是 | 入住单ID |
| message | query | String | 是 | 审批意见 |
| taskId | query | String | 是 | 流程任务ID |

**响应:** `ResponseResult`

---

### 8.5 拒绝审批

```
PUT /checkIn/reject?id={id}&message={message}&taskId={taskId}
```

院长处理—入住审批（拒绝）。完成后流转到"养老顾问处理-签约办理"。

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| id | query | Long | 是 | 入住单ID |
| message | query | String | 是 | 拒绝原因 |
| taskId | query | String | 是 | 流程任务ID |

**响应:** `ResponseResult`

---

## 九、护理等级管理 - NursingLevelController

**Base URL:** `/nursingLevel`

### 9.1 分页查询护理等级

```
GET /nursingLevel/listByPage?pageSize={pageSize}&pageNum={pageNum}&name={name}&status={status}
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| pageSize | query | Integer | 是 | 每页数量 |
| pageNum | query | Integer | 是 | 当前页 |
| name | query | String | 否 | 等级名称 |
| status | query | Integer | 否 | 状态 (0=禁用, 1=启用) |

**响应:** `ResponseResult<PageResponse<NursingLevelVo>>`

---

### 9.2 上传图片

```
POST /nursingLevel/upload
```

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| file | form-data | MultipartFile | 是 | 上传文件 |

**响应:** `ResponseResult<String>` — 返回文件名

---

## 十、待办管理 - PendingTasksController

**Base URL:** `/pending_tasks/`

### 10.1 分页查询我的待办

```
POST /pending_tasks/selectByPage
```

自动设置当前登录人为处理人。

| 参数 | 位置 | 类型 | 必填 | 说明 |
|------|------|------|------|------|
| title | body | String | 否 | 任务标题 |
| flowStatus | body | Integer | 否 | 流程状态 |
| type | body | Integer | 否 | 任务类型 |

**响应:** `ResponseResult<PageResponse<PendingTasks>>`

---

## 统一响应格式

所有接口返回 `ResponseResult<T>`:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {}
}
```

| code | 含义 |
|------|------|
| 200 | 成功 |
| 500 | 服务器错误 |
| 401 | 未授权 |

---

## 入住流程状态机

```
创建申请 → 护理部组长处理(入住评估) → 副院长处理(入住审批)
                                              ├─ 同意 → 养老顾问处理(入住配置)
                                              └─ 拒绝 → 养老顾问处理(签约办理)
```
