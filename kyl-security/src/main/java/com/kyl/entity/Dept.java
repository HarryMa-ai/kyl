package com.kyl.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.kyl.base.BaseEntity;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author WanJl
 * @version 1.0
 * @title Dept
 * @description
 * @create 2024/12/4
 */

@Data
@NoArgsConstructor
public class Dept extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 父部门编号
     */
    private String parentDeptNo;

    /**
     * 部门编号:
     */
    private String deptNo;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 排序
     */
    private Integer sortNo;

    /**
     * 数据状态（0正常 1停用）
     */
    private String dataState;

    /**
     * 负责人Id
     */
    private Long leaderId;

    /**
     * 负责人姓名
     */
    @TableField(exist = false)  // 表示该字段不是数据库字段
    private String leaderName;


}
