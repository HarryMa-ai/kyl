package com.kyl.entity;

import com.kyl.base.BaseEntity;
import com.kyl.dto.ElderDto;
import com.kyl.vo.BedVo;
import com.kyl.vo.CheckInConfigVo;
import com.kyl.vo.NursingLevelVo;
import com.kyl.vo.RoomVo;
import com.kyl.vo.retreat.ElderVo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.apache.ibatis.type.Alias;

import java.time.LocalDateTime;

/**
 * @author WanJl
 */
@Data
@ApiModel(value = "入住实体类", description="对应数据库中入住表结构")
public class CheckIn extends BaseEntity {

    @ApiModelProperty(value = "入住单号")
    private String checkInCode;

    @ApiModelProperty(value = "入住标题")
    private String title;

    @ApiModelProperty(value = "老人")
    private ElderDto elderDto;

    @ApiModelProperty(value = "其他信息")
    private String otherApplyInfo;

    @ApiModelProperty(value = "评估信息")
    private String reviewInfo;

    @ApiModelProperty(value = "老人id")
    private Long elderId;

    @ApiModelProperty(value = "养老顾问")
    private String counselor;

    @ApiModelProperty(value = "入住时间")
    private LocalDateTime checkInTime;

    @ApiModelProperty(value = "入住原因")
    private String reason;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "申请人")
    private String applicat;

    @ApiModelProperty(value = "申请人")
    private String deptNo;

    @ApiModelProperty(value = "申请人id")
    private Long applicatId;

    @ApiModelProperty(value = "申请时间")
    private LocalDateTime createTime;

    @ApiModelProperty(value = "流程状态，0:申请入住 1:入住评估 2:入住审批 3:入住配置 4:签约办理")
    private Integer flowStatus;

    @ApiModelProperty(value = "状态（1：申请中，2:已完成,3:已关闭）")
    private Integer status;

    @ApiModelProperty(value = "老人信息Vo实体")
    private ElderVo elderVo;

    @ApiModelProperty(value = "房间信息Vo实体")
    private RoomVo roomVo;

    @ApiModelProperty(value = "入住配置Vo实体")
    private CheckInConfigVo checkInConfigVo;

    @ApiModelProperty(value = "护理等级Vo实体")
    private NursingLevelVo nursingLevelVo;

    @ApiModelProperty(value = "床位信息Vo实体")
    private BedVo bedVo;

    //状态枚举类
    @Alias("CheckInFolwStatus")
    public enum FlowStatus{
        APPLY(0, "入住申请", "养老顾问"),
        REVIEW(1, "入住评估", "护理组主管"),
        APPROVAL(2, "入住审核", "院长"),
        CONFIG(3, "入住配置", "养老顾问"),
        SIGN(4, "签约办理", "法务");
        Integer code;
        String name;
        String role;

        FlowStatus(Integer code, String name, String role){
            this.code = code;
            this.name = name;
            this.role = role;
        }
        public Integer getCode(){
            return this.code;
        }

        public String getName(){
            return this.name;
        }

        public String getRole(){
            return this.role;
        }
    }

    //状态枚举类
    @Alias("CheckInStatus")
    public enum Status{
        APPLICATION(1),
        FINISHED(2),
        CLOSED(3);
        Integer code;
        Status(Integer code){
            this.code = code;
        }
        public Integer getCode(){
            return this.code;
        }
    }


}
