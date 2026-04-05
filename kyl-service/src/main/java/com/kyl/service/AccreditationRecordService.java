package com.kyl.service;


import com.kyl.entity.AccreditationRecord;
import com.kyl.mapper.AccreditationRecordMapper;
import com.kyl.mapper.UserRoleMapper;
import com.kyl.utils.ObjectUtil;
import com.kyl.vo.RecordVo;
import com.kyl.vo.UserRoleVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title AccreditationRecordService
 * @description
 * @create 2026/3/29
 */
@Service
public class AccreditationRecordService {
    @Autowired
    private StringRedisTemplate redisTemplate;
    private static final String RECORD_STEP_NO_PREFIX = "RECORD:";  //审批步骤编号前缀
    @Autowired
    private UserRoleMapper userRoleMapper;
    @Autowired
    AccreditationRecordMapper accreditationRecordMapper;
    /**
     * 保存审核记录
     */
    public void saveRecord(RecordVo recordVo){
        AccreditationRecord record = new AccreditationRecord();
        record.setApproverId(recordVo.getUserId());//审批人id
        record.setBussniessId(recordVo.getId());//业务id
        record.setCreateTime(LocalDateTime.now());//创建时间
        record.setType(recordVo.getType());//审批类型
        record.setOpinion(recordVo.getOption());//审批意见
        record.setApproverName(recordVo.getRealName());//审批人姓名
        record.setCurrentStep(recordVo.getStep());//当前审核步骤
        record.setAuditStatus(recordVo.getStatus());//审批状态
        record.setHandleType(recordVo.getHandleType());//处理类型
        //审批步骤--是自增的
        record.setStepNo(redisTemplate.boundValueOps(RECORD_STEP_NO_PREFIX+recordVo.getId()).increment());
        //寻找下一个审核人
        if (ObjectUtil.isNotEmpty(recordVo.getNextAssignee())){
            //获取审核人的姓名和角色---审核人姓名、审核人角色、审核人id
            List<UserRoleVO> userRoleList =userRoleMapper.selectByUserIdAfter(recordVo.getNextAssignee());
            UserRoleVO userRoleVo = userRoleList.get(0);    //获取审核人信息
            record.setNextApproverRole(userRoleVo.getRoleName());//下一个审核人角色
            record.setNextApprover(userRoleVo.getUserName());//下一个审核人姓名
            record.setNextApproverId(recordVo.getNextAssignee());//下一个审核人id
            record.setNextStep(recordVo.getNextStep());//下一个审核步骤
        }
        accreditationRecordMapper.insert(record);//保存审核记录

    }

    public void insert(RecordVo recordVo){
        AccreditationRecord record = new AccreditationRecord();
        record.setApproverId(recordVo.getUserId());//审批人id
        record.setBussniessId(recordVo.getId());//业务id
        record.setCreateTime(LocalDateTime.now());//创建时间
        record.setType(recordVo.getType());//审批类型
        record.setOpinion(recordVo.getOption());//审批意见
        record.setApproverName(recordVo.getRealName());//审批人姓名
        record.setCurrentStep(recordVo.getStep());//当前审核步骤
        record.setAuditStatus(recordVo.getStatus());//审批状态
        record.setHandleType(recordVo.getHandleType());//处理类型
        //审批步骤--是自增的
        record.setStepNo(redisTemplate.boundValueOps(RECORD_STEP_NO_PREFIX+recordVo.getId()).increment());
        //寻找下一个审核人
        if (ObjectUtil.isNotEmpty(recordVo.getNextAssignee())){
            //获取审核人的姓名和角色---审核人姓名、审核人角色、审核人id
            List<UserRoleVO> userRoleList =userRoleMapper.selectByUserIdAfter(recordVo.getNextAssignee());
            UserRoleVO userRoleVo = userRoleList.get(0);    //获取审核人信息
            record.setNextApproverRole(userRoleVo.getRoleName());//下一个审核人角色
            record.setNextApprover(userRoleVo.getUserName());//下一个审核人姓名
            record.setNextApproverId(recordVo.getNextAssignee());//下一个审核人id
            record.setNextStep(recordVo.getNextStep());//下一个审核步骤
        }
        accreditationRecordMapper.insert(record);//保存审核记录
    }
}