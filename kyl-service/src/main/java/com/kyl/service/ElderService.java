package com.kyl.service;


import cn.hutool.core.bean.BeanUtil;
import com.kyl.dto.ElderDto;
import com.kyl.entity.Elder;
import com.kyl.mapper.ElderMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title ElderService
 * @description
 * @create 2026/3/29
 */
@Service
@Slf4j
public class ElderService {

    // 注入Mapper
    @Resource
    private ElderMapper elderMapper;

    /**
     * 新增老人信息
     * @param elderDto 老人实体
     * @return 受影响行数
     */
    @Transactional(rollbackFor = Exception.class)
    public int insertElder(ElderDto elderDto) {
        // 基础校验：身份证号不能为空
        if (elderDto == null || elderDto.getIdCardNo() == null || elderDto.getIdCardNo().trim().isEmpty()) {
            throw new IllegalArgumentException("老人身份证号不能为空");
        }
        // 校验身份证号是否已存在
        Elder existElder = elderMapper.selectElderByIdCardNo(elderDto.getIdCardNo());
        if (existElder != null) {
            throw new RuntimeException("该身份证号已存在老人信息");
        }
        Elder elder = BeanUtil.toBean(elderDto, Elder.class);
        return elderMapper.insertElder(elderDto);
    }

    /**
     * 根据ID删除老人信息
     * @param id 老人ID
     * @return 受影响行数
     */
    @Transactional(rollbackFor = Exception.class)
    public int deleteElderById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("老人ID不能为空");
        }
        return elderMapper.deleteElderById(id);
    }

    /**
     * 根据ID更新老人信息
     * @param elder 老人实体
     * @return 受影响行数
     */
    @Transactional(rollbackFor = Exception.class)
    public int updateElderById(Elder elder) {
        if (elder == null || elder.getId() == null) {
            throw new IllegalArgumentException("老人信息或ID不能为空");
        }
        // 校验老人是否存在
        Elder existElder = elderMapper.selectElderById(elder.getId());
        if (existElder == null) {
            throw new RuntimeException("未查询到该老人信息");
        }
        return elderMapper.updateElderById(elder);
    }

    /**
     * 根据ID查询老人信息
     * @param id 老人ID
     * @return 老人实体
     */
    public Elder selectElderById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("老人ID不能为空");
        }
        return elderMapper.selectElderById(id);
    }

    /**
     * 条件查询老人列表
     * @param elder 查询条件
     * @return 老人列表
     */
    public List<Elder> selectElderList(Elder elder) {
        return elderMapper.selectElderList(elder);
    }

    /**
     * 根据身份证号查询老人信息
     * @param idCardNo 身份证号
     * @return 老人实体
     */
    public Elder selectElderByIdCardNo(String idCardNo) {
        if (idCardNo == null || idCardNo.trim().isEmpty()) {
            throw new IllegalArgumentException("身份证号不能为空");
        }
        log.info("身份证号查询");
        return elderMapper.selectElderByIdCardNo(idCardNo);
    }
}
