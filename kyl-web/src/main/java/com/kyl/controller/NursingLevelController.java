package com.kyl.controller;


import com.kyl.base.PageResponse;
import com.kyl.base.ResponseResult;
import com.kyl.service.NursingLevelService;
import com.kyl.vo.NursingLevelVo;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.boot.autoconfigure.web.servlet.MultipartAutoConfiguration;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title NursingLevelController
 * @description
 * @create 2026/2/2
 */
@RestController
@RequestMapping("/nursingLevel")
public class NursingLevelController {
    @Resource
    private NursingLevelService nursingLevelService;
    @RequestMapping("/listByPage")
    public ResponseResult<List<NursingLevelVo>> listByPage(
                                                            @Parameter(description = "每页数量", required = true)
                                                            @RequestParam("pageSize") Integer pageSize,
                                                            @Parameter(description = "当前页", required = true)
                                                            @RequestParam("pageNum") Integer pageNum,
                                                            @Parameter(description = "等级名称")
                                                            @RequestParam(value = "name", required = false) String name,
                                                            @Parameter(description = "状态（0：禁用，1：启用）")
                                                            @RequestParam(value = "status",required = false) Integer status) {
        PageResponse<NursingLevelVo> pageResponse=nursingLevelService.listByPage(pageSize, pageNum, name, status);
        return ResponseResult.success(pageResponse);
    }

    /**
     * 上传图片
     */
    @RequestMapping("/upload")
    public ResponseResult<String> upload(@RequestParam("file") MultipartFile  file) {

        return ResponseResult.success(file.getOriginalFilename());
    }
}
