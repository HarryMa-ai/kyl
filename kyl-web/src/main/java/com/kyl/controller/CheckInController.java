package com.kyl.controller;


import com.kyl.base.ResponseResult;
import com.kyl.dto.CheckInDto;
import com.kyl.service.CheckInService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author WanJl
 * @version 1.0
 * @title CheckInController
 * @description
 * @create 2026/3/22
 */
@RestController
@RequestMapping("/checkIn")
@Api(tags = "入住申请",description = "入住申请管理")
public class CheckInController {
    @Autowired
    private CheckInService checkInService;

    /**
     * 创建入住申请
     * @return 统一响应结果
     */
    @PostMapping("/create")
    @ApiOperation(value = "创建入住申请", notes = "根据入住信息创建入住申请")
    public ResponseResult createCheckIn(
            @RequestBody @ApiParam(value = "入住信息",required = true) CheckInDto checkInDto){
        return checkInService.createCheckIn(checkInDto);
    }

}
