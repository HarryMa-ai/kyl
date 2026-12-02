package com.kyl.service;


import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kyl.base.ResponseResult;
import com.kyl.constant.AccreditationRecordConstant;
import com.kyl.constant.RetreatConstant;
import com.kyl.dto.CheckInDto;
import com.kyl.dto.ElderDto;
import com.kyl.entity.CheckIn;
import com.kyl.entity.Dept;
import com.kyl.entity.Elder;
import com.kyl.entity.User;
import com.kyl.mapper.CheckInMapper;
import com.kyl.mapper.ElderMapper;
import com.kyl.mapper.UserMapper;
import com.kyl.utils.BeanConv;
import com.kyl.utils.CodeUtil;
import com.kyl.utils.ObjectUtil;
import com.kyl.utils.UserThreadLocal;
import com.kyl.vo.CheckInVo;
import com.kyl.vo.RecordVo;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.TaskService;
import org.activiti.engine.impl.identity.Authentication;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.task.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.activiti.api.process.model.builders.ProcessPayloadBuilder.setVariables;

/**
 * @author WanJl
 * @version 1.0
 * @title CheckInService
 * @description 入住服务
 * @create 2026/3/22
 */
@Service
public class CheckInService{
    @Autowired
    private ElderMapper elderMapper;
    @Autowired(required = false)
    private RepositoryService repositoryService;
    @Autowired(required = false)
    private RuntimeService runtimeService;
    @Autowired(required = false)
    private TaskService taskService;
    @Autowired
    private RedisTemplate<String, String> redisTemplate;
    @Autowired
    private CheckInMapper checkInMapper;
    @Autowired
    private DeptService deptService;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private AccreditationRecordService accreditationRecordService;
    private static final String CHECK_IN_CODE_PREFIX = "CHECK_IN:";
    /**
     * 创建入住申请
     * @return 统一响应结果
     */
    @Transactional(rollbackFor = Exception.class)
    public ResponseResult createCheckIn(CheckInDto checkInDto){
        //1、验证状态，如果老人已经发起申请，就不能再次发起
        //获取身份证号
        if(ObjectUtil.isEmpty(checkInDto))
            return ResponseResult.error("老人信息为空");
        ElderDto elderDto = checkInDto.getElderDto();
        String idCardNo = elderDto.getIdCardNo();
        Elder elder = elderMapper.selectElderByIdCardNo(idCardNo);
        //判断老人申请状态
        if(ObjectUtil.isNotEmpty(elder) && !elder.getStatus().equals(5)){
            return ResponseResult.error(elder.getName()+ "该老人已经发起申请！");
        }
        //2、保存老人信息
        String otherApplyInfo = checkInDto.getOtherApplyInfo();
        JSONObject bean = JSONUtil.parseObj(otherApplyInfo);
        elderDto.setAge(bean.getStr("age"));
        elderDto.setImage(bean.getStr("image"));
        elderDto.setSex(bean.getStr("sex"));
        elderMapper.insertElder(elderDto);
        //3、保存入住申请信息
        CheckIn checkIn = BeanConv.toBean(checkInDto, CheckIn.class);
        checkIn.setOtherApplyInfo(JSONUtil.toJsonStr(checkInDto));
        //生成编号
        CodeUtil.generateCode(CHECK_IN_CODE_PREFIX, redisTemplate, 5);
        //生成标题
        checkIn.setTitle(elderDto.getName() + "的入住申请");
        //老人id
        checkIn.setElderId(elderDto.getId());
        //疗养顾问
        String subject = UserThreadLocal.getSubject();
        User user = JSONUtil.toBean(subject, User.class);
        //申请人
        checkIn.setCounselor(user.getRealName());
        checkIn.setApplicat(user.getRealName());
        //申请人id
        checkIn.setApplicatId(user.getId());
        //部门编号
        checkIn.setDeptNo(user.getDeptNo());
        //流程状态
        checkIn.setFlowStatus(CheckIn.FlowStatus.APPLY.getCode());
        //审核状态
        checkIn.setStatus(CheckIn.Status.APPLICATION.getCode());
        checkInMapper.insertCheckIn(checkIn);
        //4、保存流程变量
        Map<String, Object> variables = setVariables(checkIn);
        //启动流程实例，并且自动完成首节点
        start(checkIn.getId(), "checkIn", user, variables, true);
        //6、保存审核记录
        //获取到下一个审核人
        Long nextAssignee = getNextAssignee("checkIn", "checkIn:" + checkIn.getId());
        //封装审核记录信息
        RecordVo recordVo = getRecordVo(
                checkIn,    //入住的对象
                user,   //当前登录的用户
                AccreditationRecordConstant.RECORD_TYPE_CHECK_IN.getCode(),// 当前入住申请的审核状态  ?? 应该自动同意
                "同意",   //操作的意见
                "发起申请-申请入住",    //当前步骤
                "护理组组长处理-入住评估",//下一步的操作人
                nextAssignee,//下一个审核人id
                AccreditationRecordConstant.RECORD_HANDLE_TYPE_PROCESSED.getCode()
        );
        //保存审核信息
        accreditationRecordService.saveRecord(recordVo);

        return ResponseResult.success();
    }
    private RecordVo getRecordVo(CheckIn checkIn, User user, Integer status, String option,
                                 String step, String nextStep, Long nextAssignee, Integer handleType){
        RecordVo record = new RecordVo();
        record.setId(checkIn.getId());//入住id
        record.setType(AccreditationRecordConstant.RECORD_TYPE_CHECK_IN.getCode());// 类型
        record.setFlowStatus(checkIn.getFlowStatus());//流程状态
        record.setHandleType(handleType);//处理类型
        record.setStatus(status);//状态
        record.setOption(option);//操作意见
        record.setNextStep(nextStep);//下一步操作
        record.setNextAssignee(nextAssignee);//下一个审核人
        record.setUserId(user.getId());//用户id
        record.setRealName(user.getRealName());//用户名称
        record.setStep(step);//当前步骤
        return record;
    }
    private Long getNextAssignee(String processKey, String businessKey) {
        //根据流程实例id和业务key查询当前任务
        Task task = taskService.createTaskQuery()
                .processDefinitionKey(processKey)
                .processInstanceBusinessKey(businessKey)
                .singleResult();
        if (task != null){
            return Long.parseLong(task.getAssignee());  //返回下一个审核人id
        }
        return null;
    }
    private Map<String, Object> setVariables(CheckIn checkIn){
        Map<String, Object> variables = new HashMap<>();
        //疗养顾问
        variables.put("assignee0", checkIn.getApplicatId());
        //其他信息
        variables.put("assigneeName", checkIn.getApplicat());
        variables.put("processTitle", checkIn.getTitle());
        //获取护理部主管
        QueryWrapper<Dept> wrapper = new QueryWrapper<>();
        wrapper.eq("dept_no", RetreatConstant.NURSING_DEPARTMENT);
        Dept dept = deptService.getOne(wrapper);
        variables.put("assignee1", dept.getLeaderId());
        //院长
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("dept_no", RetreatConstant.PRESIDENT_OFFICE);
        User user = userMapper.selectOne(queryWrapper);
        variables.put("assignee2", user.getId());
        //疗养顾问
        variables.put("assignee3", checkIn.getApplicat());
        //法务部员工
        QueryWrapper<User> queryWrapper1 = new QueryWrapper<>();
        queryWrapper1.eq("dept_no", RetreatConstant.LEGAL_DEPARTMENT);
        List<User> users = userMapper.selectList(queryWrapper1);
        if (!CollectionUtils.isEmpty(users)) {
            variables.put("assignee4", users.get(0));
        }
        //设置流程类型
        variables.put("processType", 3);
        //设置流程Code
        variables.put("processCode", checkIn.getCheckInCode());
        //流程类型状态
        variables.put("processStatus", 1);
        return variables;
    }
    private void start(Long checkInId, String processKey, User user, Map<String, Object> variables, boolean isFirst) {
        String businessKey = processKey + ":" + checkInId;
        //启动流程实例
        startProcessInstance(processKey, businessKey, variables);
        //用户登录，防止报错异常
        Authentication.setAuthenticatedUserId(user.getId().toString());
        //查询任务
        List<Task> list = taskService.createTaskQuery()
                .processDefinitionKey(processKey)
                .taskAssignee(user.getId().toString())
                .list();
        //获取流程定义
        list = list.stream().filter(t -> "0".equals(t.getFormKey()))//0表示发起入住申请，1表示入住评估处理....
                .collect(Collectors.toList());//获取发起入住申请任务
        //判断是否任务列表为空，判断是否自动处理
        if (!CollectionUtils.isEmpty(list) && isFirst) {
            for (Task task : list) {
                Map<String, Object> variables2 = new HashMap<>();
                variables2.put("processStatus", 1);
                variables2.put("ops", 1);

                //提交任务
                taskService.complete(task.getId(), variables2);
            }
        }
    }
    //启动流程实例
    private ProcessInstance startProcessInstance(String processKey, String businessKey, Map<String, Object> variables) {
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey(
                processKey,
                businessKey,
                variables
        );
        return processInstance;
    }

    public CheckInVo selectCheckInById(String id){
        CheckIn checkIn = checkInMapper.selectCheckInById(Long.parseLong(id));
        return BeanConv.toBean(checkIn, CheckInVo.class);
    }
}