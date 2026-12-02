package com.kyl.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author WanJl
 */
@Data
@Schema(description = "前端传入的参数对象")
public class CheckInOtherDto {

    /**
     * 家属信息
     */
    @Schema(description = "家属信息")
    private List<MemberElderDto> memberElderDtos;

    /**
     * 一寸照片
     */
    @Schema(description = "一寸照片")
    private String url1;

    /**
     * 身份证人像面
     */
    @Schema(description = "身份证人像面")
    private String url2;

    /**
     * 身份证国徽面
     */
    @Schema(description = "身份证国徽面")
    private String url3;



}
