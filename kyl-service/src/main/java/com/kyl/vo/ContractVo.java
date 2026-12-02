
package com.kyl.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseVo;
import com.kyl.vo.retreat.ElderVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(description = "合同信息")
public class ContractVo extends BaseVo {
    /**
     * 合同名称
     */
    @Schema(description = "合同名称")
    private String name;

    /**
     * 丙方手机号
     */
    @Schema(description = "丙方手机号")
    private String memberPhone;

    /**
     * 丙方名称
     */
    @Schema(description = "丙方名称")
    private String memberName;

    /**
     * 老人名称
     */
    @Schema(description = "老人名称")
    private String elderName;

    /**
     * 合同编号
     */
    @Schema(description = "合同编号")
    private String contractNo;

    /**
     * 合同pdf文件地址
     */
    @Schema(description = "合同pdf文件地址")
    private String pdfUrl;

    /**
     * 会员id
     */
    @Schema(description = "会员id")
    private Long memberId;

    /**
     * 老人id
     */
    @Schema(description = "老人id")
    private Long elderId;

    /**
     * 合同开始时间
     */
    @Schema(description = "合同开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    /**
     * 合同结束时间
     */
    @Schema(description = "合同结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    /**
     * 合同状态
     */
    @Schema(description = "合同状态  0：未生效，1：已生效，2：已过期, 3：已失效")
    private Integer status;

    /**
     * 排序
     */
    @Schema(description = "排序")
    private Integer sort;

    /**
     * 级别描述
     */
    @Schema(description = "级别描述")
    private String levelDesc;


    /**
     * 入住编号
     */
    @Schema(description = "入住编号")
    private String checkInNo;

    /**
     * 签约时间
     */
    @Schema(description = "签约时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime signDate;

    /**
     * 解除提交人
     */
    @Schema(description = "解除提交人")
    private String releaseSubmitter;

    /**
     * 解除时间
     */
    @Schema(description = "解除时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime releaseDate;

    /**
     * 解除pdf文件地址
     */
    @Schema(description = "解除pdf文件地址")
    private String releasePdfUrl;

    @Schema(description = "老人")
    private ElderVo elderVo;

    @Schema(description = "房间")
    private RoomVo roomVo;
}


