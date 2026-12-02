package com.kyl.entity;

import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "对应数据库中的会员表结构")
public class Member extends BaseEntity {

    /**
     * 手机号
     */
    @Schema(description = "手机号")
    private String phone;

    /**
     * 名称
     */
    @Schema(description = "名称")
    private String name;

    /**
     * 头像
     */
    @Schema(description = "头像")
    private String avatar;

    /**
     * OpenID
     */
    @Schema(description = "OpenID")
    private String openId;

    /**
     * 性别
     */
    @Schema(description = "性别")
    private int gender;

}
