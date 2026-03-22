package com.kyl.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 余额表实体类
 */
@Data
@TableName("balance")
public class Balance {

    /**
     * 主键
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 预交款余额
     */
    private BigDecimal prepaidBalance;

    /**
     * 押金金额
     */
    private BigDecimal depositAmount;

    /**
     * 欠费金额（元）
     */
    private BigDecimal arrearsAmount;

    /**
     * 支付截止时间
     */
    private Date paymentDeadline;

    /**
     * 状态（0：正常，1：退住  2：入住未缴押金）
     */
    private Integer status;

    /**
     * 老人ID
     */
    private Long elderId;

    /**
     * 老人姓名
     */
    private String elderName;

    /**
     * 床位号
     */
    private String bedNo;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 创建人id
     */
    private Long createBy;

    /**
     * 更新人id
     */
    private Long updateBy;

    /**
     * 备注
     */
    private String remark;
}