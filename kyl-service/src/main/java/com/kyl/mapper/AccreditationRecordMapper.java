package com.kyl.mapper;

import com.kyl.entity.AccreditationRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 审批记录表 Mapper 接口
 */
@Mapper
public interface AccreditationRecordMapper {

    /**
     * 新增审批记录
     * @param record 审批记录实体
     * @return 影响行数
     */
    int insert(AccreditationRecord record);

    /**
     * 根据ID删除审批记录
     * @param id 主键ID
     * @return 影响行数
     */
    int deleteById(@Param("id") Long id);

    /**
     * 根据ID更新审批记录（动态更新，非空字段才更新）
     * @param record 审批记录实体
     * @return 影响行数
     */
    int updateById(AccreditationRecord record);

    /**
     * 根据ID查询审批记录
     * @param id 主键ID
     * @return 审批记录实体
     */
    AccreditationRecord selectById(@Param("id") Long id);

    /**
     * 条件查询审批记录列表（包含多条件组合、非空判断）
     * @param record 查询条件实体
     * @return 审批记录列表
     */
    List<AccreditationRecord> selectListByCondition(AccreditationRecord record);
}