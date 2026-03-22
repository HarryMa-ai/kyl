package com.kyl.base;

/**
 * @author WanJl
 * @version 1.0
 * @title IBasicEnum
 * @description 枚举接口，定义了枚举类型应具备的基本方法
 * @create 2024/12/25
 */
public interface IBasicEnum {

    /**
     * 获取枚举成员的编码
     * @return int 编码值
     */
    public int getCode();

    /**
     * 获取枚举成员的信息
     * @return String 信息字符串
     */
    public String getMsg();

}
