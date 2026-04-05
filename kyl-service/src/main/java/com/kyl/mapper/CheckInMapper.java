package com.kyl.mapper;

import com.kyl.entity.CheckIn;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 入住申请表 Mapper 接口
 */
@Mapper
public interface CheckInMapper {

    /**
     * 新增入住申请记录
     * @param checkIn 入住申请实体
     * @return 影响行数
     */
    int insertCheckIn(CheckIn checkIn);

    /**
     * 根据ID删除入住申请记录
     * @param id 主键ID
     * @return 影响行数
     */
    int deleteCheckInById(@Param("id") Long id);

    /**
     * 根据ID动态更新入住申请记录（非空字段才更新）
     * @param checkIn 入住申请实体
     * @return 影响行数
     */
    int updateCheckInById(CheckIn checkIn);

    /**
     * 根据ID查询入住申请记录
     * @param id 主键ID
     * @return 入住申请实体
     */
    CheckIn selectCheckInById(@Param("id") Long id);

    CheckIn selectCheckInByElderId(CheckIn checkIn);
    /**
     * 多条件查询入住申请记录列表（包含非空判断、等值/模糊筛选）
     * @param checkIn 查询条件实体
     * @return 入住申请记录列表
     */
    List<CheckIn> selectCheckInList(CheckIn checkIn);

    CheckIn selectCheckInByCode(String code);
}