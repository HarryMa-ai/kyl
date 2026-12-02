package com.kyl.entity;

import com.kyl.base.BaseEntity;
import com.kyl.dto.ElderDto;
import com.kyl.vo.BedVo;
import com.kyl.vo.CheckInConfigVo;
import com.kyl.vo.NursingLevelVo;
import com.kyl.vo.RoomVo;
import com.kyl.vo.retreat.ElderVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.ibatis.type.Alias;

import java.time.LocalDateTime;

/**
 * @author WanJl
 */
@Data
@Schema(description = "对应数据库中入住表结构")
public class CheckIn extends BaseEntity {

    @Schema(description = "入住单号")
    private String checkInCode;

    @Schema(description = "入住标题")
    private String title;

    @Schema(description = "老人")
    private ElderDto elderDto;

    @Schema(description = "其他信息")
    private String otherApplyInfo;

    @Schema(description = "评估信息")
    private String reviewInfo;

    @Schema(description = "老人id")
    private Long elderId;

    @Schema(description = "养老顾问")
    private String counselor;

    @Schema(description = "入住时间")
    private LocalDateTime checkInTime;

    @Schema(description = "入住原因")
    private String reason;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "申请人")
    private String applicat;

    @Schema(description = "申请人")
    private String deptNo;

    @Schema(description = "申请人id")
    private Long applicatId;

    @Schema(description = "申请时间")
    private LocalDateTime createTime;

    @Schema(description = "流程状态，0:申请入住 1:入住评估 2:入住审批 3:入住配置 4:签约办理")
    private Integer flowStatus;

    @Schema(description = "状态（1：申请中，2:已完成,3:已关闭）")
    private Integer status;

    @Schema(description = "老人信息Vo实体")
    private ElderVo elderVo;

    @Schema(description = "房间信息Vo实体")
    private RoomVo roomVo;

    @Schema(description = "入住配置Vo实体")
    private CheckInConfigVo checkInConfigVo;

    @Schema(description = "护理等级Vo实体")
    private NursingLevelVo nursingLevelVo;

    @Schema(description = "床位信息Vo实体")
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
