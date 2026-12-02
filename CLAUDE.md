# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Identity

康悦林 (Kang Yue Lin) — 智慧疗养服务系统 (Smart Wellness Nursing Home System). A Spring Boot 2.7.4 + Java 11 multi-module Maven project for nursing home management: elderly check-in/retreat, nursing care plans, billing, room/bed management, and Activiti 7 BPMN workflow approvals.

## Build & Run

```bash
# Build the entire project (skip tests)
mvn clean compile -DskipTests

# Package the runnable jar
mvn clean package -DskipTests

# Run the application (kyl-web module, port 9995)
mvn spring-boot:run -pl kyl-web

# Run the single Activiti BPMN deployment test
mvn test -pl kyl-web -Dtest=Activiti7DeployTest
```

**Entry point:** `kyl-web/src/main/java/com/kyl/KylApplication.java` — annotates `@SpringBootApplication`, `@EnableCaching`, `@MapperScan("com.kyl.mapper")`.

**Database:** MySQL `kyl_sanatorium_db` at `192.168.200.128:3306` (root/123456). Init script: `sql/rbac_init.sql`.

**Redis:** `192.168.200.128:6379`.

**API Docs:** Knife4j/Swagger at `http://localhost:9995/doc.html`.

## Module Architecture (Bottom-Up)

```
kyl-common  — Foundation: base classes, constants, enums, exceptions, utilities
  ↑
kyl-framework  — Integration wiring: MyBatis-Plus, Druid, Swagger/Knife4j, MVC interceptors,
  ↑               JWT/security properties, Redis/Redisson, Activiti 7, XXL-Job
kyl-pay       — Trading & refund record entities/VOs (lightweight, WIP)
kyl-security  — Identity & access control: User, Role, Dept, Post, Resource management
  ↑               including JWT auth, Spring Security config, login/logout
kyl-service   — Core business logic: Elderly, CheckIn, Contract, Nursing, Billing,
  ↑               Retreat, IoT/Device, Reservation, Visit, Alerts, WebSocket, AMQP
kyl-web       — REST controllers & entry point (depends only on kyl-service), BPMN files
```

All configuration is centralized in `kyl-web/src/main/resources/application.yaml`.

## Key Packages & Responsibilities

### kyl-common
- `com.kyl.base` — `BaseEntity` (id, createTime/By, updateTime/By, dataState), `BaseDto`, `BaseVo`, `ResponseResult<T>` (uniform API envelope), `PageResponse<T>` (paginated results), `DataScope`
- `com.kyl.constant` — System constants: cache keys (`SecurityConstant`, `UserCacheConstant`, `DeptCacheConstant`), business status codes (`RetreatConstant`, `AccreditationRecordConstant`), `SuperConstant` (admin identifiers)
- `com.kyl.exception` — `BaseException`, `ProjectException`, and `GlobalExceptionHandler` (`@RestControllerAdvice`)
- `com.kyl.utils` — `JwtUtil` (token create/verify), `BeanConv` (Orika-based bean copy with LocalDate/LocalDateTime converters), `SnowflakeIdWorker` (distributed ID), `UserThreadLocal` (thread-bound current user), `AliOSSUtil`, `CodeUtil` (QR code generation), `EmptyUtil`, `RequestUtil`, `UUID`

### kyl-framework
- `com.kyl.config` — `MybatisConfig` (auto-fill handler + pagination interceptor), `SwaggerConfig` (Knife4j), `WebMvcConfig` (CORS, path matching, interceptor registration)
- `com.kyl.intercept` — `UserTokenIntercept` (validates JWT from request header), `UserInterceptor` (sets current user in ThreadLocal), `AutoFillInterceptor` (populates createBy/updateBy from current user)
- `com.kyl.properties` — `@ConfigurationProperties` for `kyl.framework.jwt.*` (secret key, TTL), `kyl.framework.security.*` (ignore URLs, default password), `kyl.framework.swagger.*`

### kyl-security
- `com.kyl.config.SecurityConfig` — Spring Security filter chain and JWT authorization manager setup
- `com.kyl.security.JwtAuthorizationManager` — Custom authorization manager that validates JWT tokens
- `com.kyl.controller` — `LoginController` (`/security`), `UserController` (`/user`), `DeptController` (`/dept`), `PostController` (`/post`), `RoleController` (`/role`), `ResourceController` (`/resource`)
- `com.kyl.entity` / `com.kyl.mapper` / `com.kyl.service` — Standard 3-layer architecture for `User`, `Role`, `Dept`, `Post`, `Resource` plus join tables (`UserRole`, `RoleResource`, `RoleDept`)
- `com.kyl.vo` — Tree-structured menu VOs (`TreeVo`, `TreeItemVo`, `MenuVo`, `MenuMetaVo`), `UserAuth` (permissions)
- MyBatis XML mappers in `kyl-security/src/main/resources/mapper/` contain custom SQL for the security domain

### kyl-service (Core Business)
- **Check-in flow** — `CheckIn` / `CheckInConfig` entities, driven by Activiti BPMN (`bpmn/checkIn.bpmn`): Initiate → Assessment → VP Approval → Selection → Contract Signing, with exclusive gateways for pass/reject/return
- **Nursing** — `NursingLevel`, `NursingProject`, `NursingPlan`, `NursingProjectPlan`, `NursingElder`, `NursingTask`
- **Billing/Finance** — `Bill`, `Balance`, `FundFlow`, `PrepaidRechargeRecord`, `RetreatBill`
- **Room management** — `Floor` → `RoomType` → `Room` → `Bed`
- **Retreat (check-out)** — `Retreat`, `RetreatBill`, with detailed VO sub-package (`vo/retreat/`) for arrears, due-back, balance calculations
- **IoT** — `Device`, `DeviceData`
- **Workflow** — `ActFlowCommMapper` / `ActFlowCommService` provides common Activiti query helpers; `PendingTasks` tracks approval tasks
- `com.kyl.websocket` — WebSocket support for real-time updates
- MyBatis XML mappers in `kyl-service/src/main/resources/mapper/` for complex business queries

### kyl-web
- Controllers: `CheckInController` (`/checkIn`), `NursingLevelController` (`/nursingLevel`), `PendingTasksController` (`/pending_tasks/`), `ApplicationsController` (`/applications`)
- `com.kyl.bpmn/` — Duplicate BPMN definitions for Activiti deployment at runtime

### kyl-pay
- `Trading` / `RefundRecord` entities and VOs — payment module foundation (no controllers/mappers yet)

## Database Conventions

- MySQL 8.0.19, tables prefixed with `sys_` (configured via MyBatis-Plus `tablePrefix`)
- All entities extend `BaseEntity` which includes: `id` (Snowflake ID), `createTime`, `createBy`, `updateTime`, `updateBy`, `dataState` (0=enabled, 1=disabled)
- MyBatis-Plus auto-fill populates `createTime`/`createBy` on insert and `updateTime`/`updateBy` on update, sourced from `UserThreadLocal`
- Global ID strategy: auto (Snowflake via `SnowflakeIdWorker`)

## API Patterns

- Uniform response envelope: `ResponseResult<T>` with fields `code`, `msg`, `data`, `success`
- Paginated endpoints return `ResponseResult<PageResponse<T>>`
- HTTP method conventions: POST for queries (even reads use POST with body), PUT for creation, PATCH for updates/status toggles, DELETE for deletes
- JWT token passed via `Authorization` header; token contains user info extracted by `UserTokenIntercept` and stored in `UserThreadLocal`

## Key Config Properties (application.yaml)

| Property | Value |
|----------|-------|
| `server.port` | 9995 |
| `spring.datasource.url` | `jdbc:mysql://192.168.200.128:3306/kyl_sanatorium_db` |
| `spring.redis.host` | `192.168.200.128` |
| `mybatis-plus.global-config.db-config.table-prefix` | `sys_` |
| `mybatis-plus.global-config.db-config.logic-delete-value` / `logic-not-delete-value` | 1 / 0 on field `isEnabled` |
| `kyl.framework.jwt.ttl` | 3600000 (1 hour) |

## Frontend

The project includes a Vue.js + TypeScript frontend (referenced by `npx vue-tsc` in Claude Code permissions). The frontend is served separately and communicates with the backend via REST APIs at port 9995.
