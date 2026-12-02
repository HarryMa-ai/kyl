package com.kyl.vo;

import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class NursingTaskVo extends BaseVo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "护理员id")
    private Long nursingId;

    @Schema(description = "老人id")
    private Long elderId;

    @Schema(description = "项目id")
    private Integer projectId;

    @Schema(description = "床位编号")
    private String bedNumber;

    @Schema(description = "任务类型（0：月度任务，1订单任务）")
    private Byte taskType;

    @Schema(description = "预计服务时间")
    private LocalDateTime estimatedServerTime;

    @Schema(description = "执行记录")
    private String mark;

    @Schema(description = "取消原因")
    private String cancelReason;

    @Schema(description = "状态  1待执行 2已执行 3已关闭 ")
    private Integer status;

    @Schema(description = "关联单据编号")
    private String relNo;

    @Schema(description = "执行图片")
    private String taskImage;

    @Schema(description = "护理项目名称")
    private String projectName;

    @Schema(description = "老人名称")
    private String elderName;

    @Schema(description = "护理员名称")
    private List<String> nursingName;

    @Schema(description = "护理等级名称")
    private String lName;

    @Schema(description = "年龄")
    private String age;

    @Schema(description = "头像")
    private String image;

    @Schema(description = "性别")
    private String sex;
}