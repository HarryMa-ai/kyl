package com.kyl.mapper;


import com.kyl.dto.ElderDto;
import com.kyl.entity.Elder;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title ElderMapper
 * @description
 * @create 2026/3/22
 */
@Mapper
public interface ElderMapper {

    /**
     * 新增老人信息
     *
     * @param elderDto 老人实体
     * @return 影响行数
     */
    int insertElder(ElderDto elderDto);

    /**
     * 根据ID删除老人信息
     *
     * @param id 老人ID
     * @return 影响行数
     */
    int deleteElderById(@Param("id") Long id);

    /**
     * 根据ID更新老人信息（动态更新，只更新非空字段）
     *
     * @param elder 老人实体
     * @return 影响行数
     */
    int updateElderById(Elder elder);

    /**
     * 根据ID查询老人信息
     *
     * @param id 老人ID
     * @return 老人实体
     */
    Elder selectElderById(@Param("id") Long id);

    /**
     * 条件查询老人列表（支持多条件组合查询）
     *
     * @param elder 查询条件（支持姓名、身份证号、状态、手机号等）
     * @return 老人列表
     */
    List<Elder> selectElderList(Elder elder);

    /**
     * 根据身份证号查询老人信息
     *
     * @param idCardNo 身份证号
     * @return 老人实体
     */
    Elder selectElderByIdCardNo(@Param("idCardNo") String idCardNo);
}
