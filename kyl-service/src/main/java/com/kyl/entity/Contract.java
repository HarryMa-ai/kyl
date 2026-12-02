package com.kyl.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyl.base.BaseEntity;
import com.kyl.vo.RoomVo;
import com.kyl.vo.retreat.ElderVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 合同实体类
 */
@Data
@Schema(description = "对应数据库中的合同表结构")
public class Contract extends BaseEntity {

    @Schema(description = "合同名称")
    private String name;

    @Schema(description = "丙方手机号")
    private String memberPhone;

    @Schema(description = "丙方名称")
    private String memberName;

    @Schema(description = "老人名称")
    private String elderName;

    @Schema(description = "合同编号")
    private String contractNo;

    @Schema(description = "合同pdf文件地址")
    private String pdfUrl;

    @Schema(description = "会员id")
    private Long memberId;

    @Schema(description = "老人id")
    private Long elderId;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "合同开始时间")
    private LocalDateTime startTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "合同结束时间")
    private LocalDateTime endTime;

    @Schema(description = "合同状态")
    private Integer status;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "级别描述")
    private String levelDesc;

    @Schema(description = "入住编号")
    private String checkInNo;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "签约时间")
    private LocalDateTime signDate;

    @Schema(description = "解除提交人")
    private String releaseSubmitter;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "解除时间")
    private LocalDateTime releaseDate;

    @Schema(description = "解除pdf文件地址")
    private String releasePdfUrl;

    @Schema(description = "老人VO实体类")
    private ElderVo elderVo;

    @Schema(description = "房间VO实体类")
    private RoomVo roomVo;
}

