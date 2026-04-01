package com.kyl.mapper;

import com.kyl.entity.CheckInConfig;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 入住配置表 Mapper接口
 */
@Mapper
public interface CheckInConfigMapper {

    /**
     * 新增入住配置
     */
    int insert(CheckInConfig config);

    /**
     * 根据ID删除
     */
    int deleteById(Long id);

    /**
     * 根据ID动态更新
     */
    int updateById(CheckInConfig config);

    /**
     * 根据ID查询
     */
    CheckInConfig selectById(Long id);

    /**
     * 动态条件查询列表
     */
    List<CheckInConfig> selectList(@Param("query") CheckInConfig query);

    /**
     * 批量插入
     */
    int batchInsert(@Param("list") List<CheckInConfig> list);
}