
package com.kyl.dto;

import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 客户老人关联实体类
 */
@Data
@Schema(description = "前端传入的参数对象")
public class MemberElderDto extends BaseDto {

    /**
     * 客户id
     */
    @Schema(description = "客户id")
    private Long memberId;

    /**
     * 老人id
     */
    @Schema(description = "老人id")
    private Long elderId;



    /**
     * 姓名
     */
    @Schema(description = "姓名")
    private String name;

    /**
     * 身份证号
     */
    @Schema(description = "身份证号")
    private String idCard;

    /**
     * 手机号
     */
    @Schema(description = "手机号")
    private String phone;


    /**
     * 关系
     */
    @Schema(description = "关系")
    private String refName;

    /**
     * 关系Id
     */
    @Schema(description = "关系Id")
    private String refId;
}


