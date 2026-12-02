package com.kyl.controller;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.kyl.base.ResponseResult;
import com.kyl.websocket.WebSocketMessage;
import com.kyl.websocket.WebSocketSessionManager;
import com.kyl.constant.AccreditationRecordConstant;
import com.kyl.dto.CheckInDto;
import com.kyl.dto.ElderDto;
import com.kyl.dto.MemberElderDto;
import com.kyl.entity.AccreditationRecord;
import com.kyl.entity.CheckIn;
import com.kyl.entity.User;
import com.kyl.mapper.CheckInMapper;
import com.kyl.service.AccreditationRecordService;
import com.kyl.service.ActFlowCommService;
import com.kyl.service.CheckInService;
import com.kyl.utils.ObjectUtil;
import com.kyl.utils.UserThreadLocal;
import com.kyl.vo.CheckInVo;
import com.kyl.vo.RecordVo;
import com.kyl.vo.retreat.TasVo;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author WanJl
 * @version 1.0
 * @title CheckInController
 * @description
 * @create 2026/3/22
 */
@RestController
@RequestMapping("/checkIn")
@Tag(name = "入住申请", description = "入住申请管理")
public class CheckInController {
    @Autowired
    private CheckInService checkInService;
    @Autowired
    private CheckInMapper checkInMapper;
    @Autowired
    private ActFlowCommService actFlowCommService;
    @Autowired
    private AccreditationRecordService accraditationRecordService;
    @Autowired
    private WebSocketSessionManager sessionManager;
    /**
     * 创建入住申请
     * @return 统一响应结果
     */
    @PostMapping("/create")
    @Operation(summary = "创建入住申请", description = "根据入住信息创建入住申请")
    public ResponseResult createCheckIn(
            @RequestBody @Parameter(description = "入住信息", required = true) CheckInDto checkInDto){
        return checkInService.createCheckIn(checkInDto);
    }

/**
 * 查询入住信息
 * @param code 入住编码
 * @param assigneeId 处理人ID
 * @param flowStatus 流程状态
 * @param taskId 任务Id
 * @return 统一返回对象<入住表单VO对象>
 */
    @GetMapping
    public ResponseResult<TasVo> getCheckIn(@RequestParam @Parameter(description = "入住编码") String code,
                                     @RequestParam @Parameter(description = "处理人ID") String assigneeId,
                                     @RequestParam @Parameter(description = "流程状态") Integer flowStatus,
                                     @RequestParam(required = false) @Parameter(description = "任务Id") String taskId){
        //1、查询入住单：根据传入的入住单编码 code，从数据库中查询对应的入住信息，并将查询结果 CheckIn对象转换为 CheckInVo视图对象。
        CheckIn checkIn = checkInMapper.selectCheckInByCode(code);
        if(ObjectUtil.isEmpty(checkIn))
            return ResponseResult.error("入住单不存在");
        CheckInVo checkInVo = BeanUtil.toBean(checkIn, CheckInVo.class);
        //2、解析附加申请信息：检查 checkInVo中的 otherApplyInfo字段。如果该字段不为空，将其解析为 JSONObject，并从该 JSONObject中进一步解析出嵌套的 otherApplyInfo、memberElderDtos和 elderDto数据，分别填充到 checkInVo的相应属性中，同时提取出 url1、url2、url3字段。
        String otherApplyInfo = checkInVo.getOtherApplyInfo();
        checkInVo.setOtherApplyInfo(otherApplyInfo);
        if(ObjectUtil.isEmpty(otherApplyInfo))
            return ResponseResult.error("附加申请信息不存在");
        JSONObject object = (JSONObject) JSONUtil.parse(otherApplyInfo);
        String checkInOtherDto = object.getStr("checkInOtherDto");
        JSONObject object1 = JSONUtil.parseObj(checkInOtherDto);
        if(ObjectUtil.isEmpty(checkInOtherDto))
            return ResponseResult.error("入住其他信息不存在");
        List<MemberElderDto> memberElderList = JSONUtil.toList(
                object1.getJSONArray("memberElderDtos"),
                MemberElderDto.class
        );
        ElderDto elderDto = checkInVo.getElderDto();
        if(ObjectUtil.isEmpty(memberElderList))
            return ResponseResult.error("成员信息不存在");
        checkInVo.setMemberElderDtos(memberElderList);
        checkInVo.setElderDto(elderDto);
        checkInVo.setUrl1(object.getStr("url1"));
        checkInVo.setUrl2(object.getStr("url2"));
        checkInVo.setUrl3(object.getStr("url3"));
        //3、处理流程状态：判断传入的 flowStatus参数是否小于 0。如果小于 0，则忽略传入值，使用从数据库查询出的入住单的 flowStatus作为当前流程状态。
        if(flowStatus < 0)
            flowStatus = checkIn.getFlowStatus();
        //4、确定前端展示逻辑：初始化 isShow为 1（默认展示详细信息）。如果传入了有效的 taskId，则调用 actFlowCommService.isCurrentUserAndStep方法，根据任务ID、传入的流程状态和数据库中的流程状态，动态判断当前步骤和展示逻辑（0：只展示操作记录；1：展示详细信息），并更新 isShow的值。
        if(ObjectUtil.isEmpty(assigneeId))
            return ResponseResult.error("处理人ID为空");
        int userAndStep = actFlowCommService.isCurrentUserAndStep(taskId
                ,flowStatus
                ,checkIn.getStatus());
        checkInVo.setIsShow(userAndStep);
        //5、构建返回对象：创建 TasVo对象，将包含处理后的附加信息和 isShow标志的 checkInVo设置到 TasVo中，同时设置返回对象中的 isShow和流程类型（此处固定为 3，代表“入住”）。
        TasVo tasVo = new TasVo();
        tasVo.setCheckIn(checkInVo);
        tasVo.setIsShow(userAndStep);
        tasVo.setType(3);
        //6、查询审批记录：根据入住单的ID和固定的任务类型标识（PendingTasksConstant.TASK_TYPE_CHECK_IN），查询该入住单对应的所有审批记录，并将其设置到 TasVo对象中。
        List<AccreditationRecord> records = actFlowCommService.findApprovalRecords(
                checkIn.getId(),
                AccreditationRecordConstant.RECORD_TYPE_CHECK_IN.getCode()
        );
        tasVo.setAccreditationRecords(records);
        //7、返回结果：将构建完成的 TasVo对象包装成 ResponseResult并返回。
        return ResponseResult.success(tasVo);
    }

    @PostMapping("/")
    @Operation(summary = "评估", description = "传入入住对象")
    public ResponseResult review(@RequestBody @Parameter(description = "入住对象", required = true) CheckInDto checkInDto){
        //1. **查询并更新入住单**：根据传入的 `CheckInDto` 对象中的 ID，从数据库中查询对应的入住单 `CheckIn`。将入住单的流程状态 `flowStatus` 更新为“审批中”（`CheckIn.FlowStatus.APPROVAL.getCode()`），并将传入的 `CheckInDto` 对象序列化为 JSON 字符串，保存为健康评估数据 `reviewInfo`。最后更新数据库中的入住单记录。
        CheckIn checkIn = checkInMapper.selectCheckInById(checkInDto.getId());
        checkIn.setFlowStatus(CheckIn.FlowStatus.APPROVAL.getCode());
        String jsonStr = JSONUtil.toJsonStr(checkInDto);
        checkIn.setReviewInfo(jsonStr);
        checkInMapper.updateCheckInById(checkIn);
        //2. **获取当前操作用户**：从当前线程的本地变量中获取用户主题信息 `subject`，并将其反序列化为 `User` 对象，以获取执行评估操作的用户身份。
        String subject = UserThreadLocal.getSubject();
        User user = JSONUtil.toBean(subject, User.class);
        //3. **完成流程任务**：调用流程服务 `actFlowCommService.completeProcess` 方法，完成与当前 `checkInDto` 中 `taskId` 关联的流程任务。传入的参数表明任务由当前用户完成，处理结果为“通过”（参数 `1`），不设置新的流程变量。
        HashMap<String, Object> variables = new HashMap<>();
        variables.put("comment", "评估完成");
        variables.put("assignee", user.getId());
        actFlowCommService.completeProcess(
                checkInDto.getTaskId(),       // 任务ID
                user.getId(),      // 当前处理人ID
                null                         // 流程变量（无需则传null）
        );
        //4. **获取下一步处理人**：根据流程定义键（"checkIn-new"）和业务标识（"checkIn-new:" + 入住单ID），调用流程服务获取下一步任务的处理人ID（`nextAssignee`）。
        Long nextAssignee = actFlowCommService.getNextAssignee(
                "checkIn-new",               // 流程定义键
                "checkIn-new:" + checkIn.getId(), // 业务标识
                -1
        );
  /*
    5. **记录审批操作**：调用 `getRecordVo` 方法，构建一个操作记录对象 `RecordVo`。该记录包含以下关键信息：
       - 关联的入住单和当前操作用户
       - 审核状态为“通过”（`AccraditationRecordConstant.AUDIT_STATUS_PASS`）
       - 处理意见为“同意”
       - 描述当前处理环节为“护理部组长处理-入住评估”
       - 描述下一处理环节为“院长处理-入住审批”
       - 指定下一步处理人 (`nextAssignee`)
       - 记录处理类型为“已处理”（`AccraditationRecordConstant.RECORD_HANDLE_TYPE_PROCESSED`）
    */
        RecordVo recordVo = new RecordVo();
        recordVo.setId(checkIn.getId());
        recordVo.setUserId(user.getId());
        recordVo.setRealName(user.getRealName());
        recordVo.setType(AccreditationRecordConstant.RECORD_TYPE_CHECK_IN.getCode());
        recordVo.setStatus(AccreditationRecordConstant.AUDIT_STATUS_PASS.code);
        recordVo.setOption("同意");
        recordVo.setStep("护理部组长处理-入住评估");
        recordVo.setNextStep("副院长处理-入住审批");
        recordVo.setNextAssignee(nextAssignee);
        recordVo.setHandleType(AccreditationRecordConstant.RECORD_HANDLE_TYPE_PROCESSED.code);
        //6. **保存操作记录**：将构建好的 `RecordVo` 对象通过 `accraditationRecordService.insert` 方法持久化到数据库，形成一条审批历史。
        accraditationRecordService.insert(recordVo);
        //7. **WebSocket 推送**: 通知下一步处理人
        if (nextAssignee != null) {
            sessionManager.sendToUser(nextAssignee.toString(),
                    WebSocketMessage.checkinStatus(Map.of(
                            "title", checkIn.getTitle(),
                            "step", "入住评估",
                            "status", "待审批"
                    )));
        }
        //8. **返回结果**：操作成功后，返回一个成功的 `ResponseResult` 响应。
        return ResponseResult.success();
    }

    @PutMapping("/submit")
    @Operation(summary = "同意")
    public ResponseResult submitCheckIn(
            @RequestParam @Parameter(description = "入住Id") Long id,
            @RequestParam @Parameter(description = "审批意见") String message,
            @RequestParam @Parameter(description = "任务Id") String taskId) {
        //1.获取并更新入住单状态：根据传入的入住单ID id，从数据库查询对应的 CheckIn记录。将其流程状态 flowStatus更新为“配置”状态（CheckIn.FlowStatus.CONFIG.getCode()），并更新数据库。
        CheckIn checkIn = checkInMapper.selectCheckInById(id);
        checkIn.setFlowStatus(CheckIn.FlowStatus.CONFIG.getCode());
        checkInMapper.updateCheckInById(checkIn);
        //2.获取当前操作用户：从当前线程的本地变量中获取用户主题信息 subject，并将其反序列化为 User对象，以确认执行“同意”操作的用户身份。
        String subject = UserThreadLocal.getSubject();
        User user = JSONUtil.toBean(subject, User.class);
        //3.完成审批流程任务：调用流程服务 actFlowCommService.completeProcess方法，完成与传入参数 taskId关联的当前流程任务。这标志着“院长审批”环节结束，流程将根据定义推进。传入的参数表示任务由当前用户完成，处理结果为“同意”（参数1），不设置新的流程变量。
        HashMap<String, Object> variables = new HashMap<>();
        variables.put("ops", 1);
        variables.put("comment", "同意入住申请");
        actFlowCommService.completeProcess(taskId, user.getId(), variables);
        //4.确定下一步处理人：为了记录操作历史，需要明确下一步的处理环节和责任人。代码重新查询了一次入住单（此处查询checkIn1可能是为了获取最新数据，但直接使用已更新的checkIn对象中的applicatId理论上也可行），从中取出申请人ID (applicatId)，并将其指定为下一步“养老顾问处理-入住配置”环节的处理人(userId)。
        Long nextAssignee = actFlowCommService.getNextAssignee("checkIn", id.toString(), 1);
        Long applicatId = checkIn.getApplicatId();
        //5.记录审批操作历史：调用 getRecordVo方法，构建一个审批记录对象 RecordVo。该记录包含以下关键信息：
        RecordVo recordVo = new RecordVo();
        //6.关联业务与操作人：当前入住单和操作用户。
        recordVo.setId(id);
        recordVo.setUserId(applicatId);
        //7.操作结果：审核状态为“通过”。
        recordVo.setStatus(AccreditationRecordConstant.AUDIT_STATUS_PASS.code);
        //8.审批意见：使用传入的 message参数。
        recordVo.setOption(message);
        //9.环节描述：明确本环节为“院长处理-入住审批”，下一环节为“养老顾问处理-入住配置”。
        recordVo.setStep("院长处理-入住审批");
        recordVo.setNextStep("养老顾问处理-入住配置");
        //10.指定下一步处理人：即上一步获取的申请人ID (userId)。
        recordVo.setNextAssignee(nextAssignee);
        //11.记录类型：标记为“审批”类型。
        recordVo.setHandleType(AccreditationRecordConstant.RECORD_HANDLE_TYPE_AUDIT.code);
        //12.保存操作记录：将构建好的 RecordVo对象通过服务保存到数据库，形成一条完整的审批历史。
        accraditationRecordService.insert(recordVo);
        //13.WebSocket 推送: 通知申请人审批结果
        sessionManager.sendToUser(applicatId.toString(),
                WebSocketMessage.checkinStatus(Map.of(
                        "title", checkIn.getTitle(),
                        "step", "院长审批",
                        "status", "审批通过"
                )));
        //14.返回结果：操作全部成功后，返回一个表示操作成功的响应。
        return ResponseResult.success();
    }

    /**
     * 审核拒绝
     * @param id  入住单code
     * @param message   拒绝原因
     * @param taskId  任务Id
     * @return
     */
    @PutMapping("/reject")
    @Operation(summary = "审核拒绝")
    public ResponseResult auditReject(
            @RequestParam @Parameter(description = "入住Id") Long id,
            @RequestParam @Parameter(description = "拒绝原因") String message,
            @RequestParam @Parameter(description = "任务Id") String taskId) {
        //1.获取并更新入住单状态：根据传入的入住单ID id，从数据库查询对应的 CheckIn记录。将其流程状态 flowStatus更新为“配置”状态（CheckIn.FlowStatus.CONFIG.getCode()），并更新数据库。
        CheckIn checkIn = checkInMapper.selectCheckInById(id);
        checkIn.setFlowStatus(CheckIn.FlowStatus.CONFIG.getCode());
        checkInMapper.updateCheckInById(checkIn);
        //2.获取当前操作用户：从当前线程的本地变量中获取用户主题信息 subject，并将其反序列化为 User对象，以确认执行“同意”操作的用户身份。
        String subject = UserThreadLocal.getSubject();
        User user = JSONUtil.toBean(subject, User.class);
        //3.完成审批流程任务：调用流程服务 actFlowCommService.completeProcess方法，完成与传入参数 taskId关联的当前流程任务。这标志着“院长审批”环节结束，流程将根据定义推进。传入的参数表示任务由当前用户完成，处理结果为“拒绝”（参数2），不设置新的流程变量。
        HashMap<String, Object> variables = new HashMap<>();
        variables.put("ops", 2);
        variables.put("comment", "拒绝入住申请");
        actFlowCommService.completeProcess(taskId, user.getId(), variables);
        //4.确定下一步处理人：为了记录操作历史，需要明确下一步的处理环节和责任人。代码重新查询了一次入住单（此处查询checkIn1可能是为了获取最新数据，但直接使用已更新的checkIn对象中的applicatId理论上也可行），从中取出申请人ID (applicatId)，并将其指定为下一步“养老顾问处理-签约办理”环节的处理人(userId)。
        Long nextAssignee = actFlowCommService.getNextAssignee("checkIn", id.toString(), 2);
        Long applicatId = checkIn.getApplicatId();
        //5.记录审批操作历史：调用 getRecordVo方法，构建一个审批记录对象 RecordVo。该记录包含以下关键信息：
        RecordVo recordVo = new RecordVo();
        //6.关联业务与操作人：当前入住单和操作用户。
        recordVo.setId(id);
        recordVo.setUserId(applicatId);
        //7.操作结果：审核状态为“拒绝”。
        recordVo.setStatus(AccreditationRecordConstant.AUDIT_STATUS_REJECT.code);
        //8.审批意见：使用传入的 message参数。
        recordVo.setOption(message);
        //9.环节描述：明确本环节为“院长处理-入住审批”，下一环节为“养老顾问处理-签约办理”。
        recordVo.setStep("院长处理-入住审批");
        recordVo.setNextStep("养老顾问处理-签约办理");
        //10.指定下一步处理人：即上一步获取的申请人ID (userId)。
        recordVo.setNextAssignee(nextAssignee);
        //11.记录类型：标记为“已处理”类型。
        recordVo.setHandleType(AccreditationRecordConstant.RECORD_HANDLE_TYPE_PROCESSED.code);
        //12.保存操作记录：将构建好的 RecordVo对象通过服务保存到数据库，形成一条完整的审批历史。
        accraditationRecordService.insert(recordVo);
        //13.WebSocket 推送: 通知申请人审批结果（拒绝）
        sessionManager.sendToUser(applicatId.toString(),
                WebSocketMessage.checkinStatus(Map.of(
                        "title", checkIn.getTitle(),
                        "step", "院长审批",
                        "status", "审批拒绝",
                        "reason", message
                )));
        //14.返回结果：操作全部成功后，返回一个表示操作成功的响应。
        return ResponseResult.success();
    }
}
