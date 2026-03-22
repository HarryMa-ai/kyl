package com.kyl.utils;


/**
 * @author WanJl
 * @version 1.0
 * @title ConvertHandler
 * @description 特殊类型转换器
 * @create 2024/12/25
 */
public interface ConvertHandler<O, T> {
    /**
     * 特殊对象类型转换
     * @param originObject 源对象
     * @param targetObject 目标对象
     */
    void map(O originObject, T targetObject);
}
