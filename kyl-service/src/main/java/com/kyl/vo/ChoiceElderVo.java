package com.kyl.vo;


import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 老人实体类
 */
@Data
@Schema(description = "选择老人实体类")
public class ChoiceElderVo {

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
    private String idCardNo;

    /**
     * 联系方式
     */
    @Schema(description = "联系方式")
    private String phone;
    /**
     * 入住开始时间
     */
    @Schema(description = "入住开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String checkInStartTime;

    /**
     * 入住结束时间
     */
    @Schema(description = "入住结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String checkInEndTime;

    /**
     * 护理等级
     */
    @Schema(description = "护理等级")
    private String nursingLevelName;

    /**
     * 入住床位
     */
    @Schema(description = "入住床位")
    private String bedNo;

    /**
     * 签约合同
     */
    @Schema(description = "签约合同")
    private String contractName;

    /**
     * 合同URL
     */
    @Schema(description = "合同URL")
    private String contractUrl;

    /**
     * 合同编号
     */
    @Schema(description = "合同编号")
    private String contractNo;

    /**
     * 养老顾问
     */
    @Schema(description = "养老顾问")
    private String counselor;


    @Schema(description = "护理员名称")
    private String nursingName;

}
