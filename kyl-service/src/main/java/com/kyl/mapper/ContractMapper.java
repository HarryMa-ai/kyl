package com.kyl.mapper;

import com.kyl.entity.Contract;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 合同表 Mapper 接口
 * 包含基础增删改查及合同业务专属查询能力
 */
@Mapper
public interface ContractMapper {

    /**
     * 新增合同记录
     * @param contract 合同实体
     * @return 受影响行数
     */
    int insert(Contract contract);

    /**
     * 根据ID删除合同记录
     * @param id 主键ID
     * @return 受影响行数
     */
    int deleteById(Long id);

    /**
     * 批量删除合同记录
     * @param ids 主键ID集合
     * @return 受影响行数
     */
    int deleteBatchIds(@Param("ids") List<Long> ids);

    /**
     * 根据ID更新合同记录（动态更新非空字段）
     * @param contract 合同实体
     * @return 受影响行数
     */
    int updateById(Contract contract);

    /**
     * 根据ID查询合同记录
     * @param id 主键ID
     * @return 合同实体
     */
    Contract selectById(Long id);

    /**
     * 多条件查询合同列表
     * 支持：老人ID、会员ID、合同状态、合同编号、时间范围等条件组合
     * @param contract 查询条件
     * @return 合同记录列表
     */
    List<Contract> selectList(Contract contract);

    /**
     * 根据老人ID查询合同（单条，老人唯一有效合同）
     * @param elderId 老人ID
     * @return 合同实体
     */
    Contract selectByElderId(Long elderId);

    /**
     * 根据合同编号查询合同
     * @param contractNo 合同编号
     * @return 合同实体
     */
    Contract selectByContractNo(@Param("contractNo") String contractNo);

    /**
     * 查询指定状态的有效合同（未过期+指定状态）
     * @param status 合同状态
     * @param currentTime 当前时间（用于判断未过期）
     * @return 合同列表
     */
    List<Contract> selectValidContractByStatus(@Param("status") Integer status, @Param("currentTime") LocalDateTime currentTime);
}
