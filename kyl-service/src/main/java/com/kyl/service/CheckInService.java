package com.kyl.service;


import com.kyl.base.ResponseResult;
import com.kyl.dto.CheckInDto;
import org.springframework.stereotype.Service;

/**
 * @author WanJl
 * @version 1.0
 * @title CheckInService
 * @description 入住服务
 * @create 2026/3/22
 */
@Service
public class CheckInService {
    /**
     * 创建入住申请
     * @return 统一响应结果
     */
    public ResponseResult createCheckIn(CheckInDto checkInDto){
        //1、验证状态，如果老人已经发起申请，就不能再次发起

        //2、保存老人信息

        //3、保存入住申请信息

        //4、保存流程变量

        //启动流程实例，并且自动完成首节点

        //6、保存审核记录
        return null;
    }
}