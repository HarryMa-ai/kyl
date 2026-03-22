package com.kyl.mapper;

import com.kyl.entity.Balance;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 余额表 Mapper 接口
 */
@Mapper
public interface BalanceMapper {

    /**
     * 新增余额记录
     * @param balance 余额实体
     * @return 影响行数
     */
    int insert(Balance balance);

    /**
     * 根据ID删除余额记录
     * @param id 主键ID
     * @return 影响行数
     */
    int deleteById(@Param("id") Long id);

    /**
     * 根据ID动态更新余额记录（非空字段才更新）
     * @param balance 余额实体
     * @return 影响行数
     */
    int updateById(Balance balance);

    /**
     * 根据ID查询余额记录
     * @param id 主键ID
     * @return 余额实体
     */
    Balance selectById(@Param("id") Long id);

    /**
     * 多条件查询余额记录列表（包含非空判断、范围筛选）
     * @param balance 查询条件实体
     * @return 余额记录列表
     */
    List<Balance> selectListByCondition(Balance balance);
}