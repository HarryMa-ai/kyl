
package com.kyl.vo;

import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户信息DTO
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "用户信息DTO")
public class MemberVo extends BaseVo {
    /**
     * 认证id
     */
    @Schema(description = "认证id")
    private String authId;
    /**
     * 身份证号
     */
    @Schema(description = "身份证号")
    private String idCardNo;
    /**
     * 身份证号是否认证 1认证
     */
    @Schema(description = "身份证号是否认证 1认证")
    private Integer idCardNoVerify;
    /**
     * 手机号
     */
    @Schema(description = "手机号")
    private String phone;
    /**
     * 姓名
     */
    @Schema(description = "姓名")
    private String name;

    @Schema(description = "头像")
    private String avatar;

    @Schema(description = "openId")
    private String openId;

    /**
     * 性别
     */
    @Schema(description = "性别")
    private Integer sex;

    /**
     * 生日
     */
    @Schema(description = "生日")
    private String birthday;

    /**
     * 下单次数
     */
    @Schema(description = "下单次数")
    private Integer orderCount;

    /**
     * 是否签约
     */
    @Schema(description = "是否签约")
    private String isSign;

    /**
     * 老人姓名
     */
    @Schema(description = "老人姓名")
    private String elderNames;

}


