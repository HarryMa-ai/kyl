package com.kyl.vo.retreat;

import com.kyl.entity.AccreditationRecord;
import com.kyl.entity.RescissionContract;
import com.kyl.entity.Retreat;
import com.kyl.entity.RetreatBill;
import com.kyl.vo.CheckInVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author WanJl
 */
@Data
@Schema(description = "退住审批VO")
public class TasVo {

    /**
     * 退住信息
     */
    @Schema(description = "退住信息")
    private Retreat retreat;

    /**
     * 入住信息
     */
    @Schema(description = "入住信息")
    private CheckInVo checkIn;

    /**
     * 类型 1退住 2请假 3入住
     */
    @Schema(description = "类型 1退住 2请假 3入住")
    private Integer type;

    @Schema(description = "下一审批人")
    private String nextApprover;

    /**
     * 审批记录
     */
    @Schema(description = "审批记录")
    private List<AccreditationRecord> accreditationRecords;

    /**
     * 是否展示退住数据
     * 0:其他用户，审核中
     * 1:当前为审核人，可以正常查看数据
     */
    @Schema(description = "是否展示退住数据")
    private Integer isShow;

    /**
     * 解除协议
     */
    @Schema(description = "解除协议")
    private RescissionContract rescissionContract;

    /**
     * 退住账单
     */
    @Schema(description = "退住账单")
    private RetreatBillVo retreatBillVo;

    /**
     * 账单json数据
     */
    @Schema(description = "账单json数据")
    private String billJson;

    /**
     * 是否显示撤回
     */
    @Schema(description = "是否显示撤回")
    private Boolean isRevocation;

    /**
     * 最终的账单数据
     */
    @Schema(description = "最终的账单数据")
    private RetreatBill retreatBill;





}
