package com.kyl.vo.retreat;

import com.kyl.vo.BalanceVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author WanJl
 */
@Data
@Schema(description = "退住账单")
public class RetreatBillVo {

    /**
     * 应退（月度账单+小程序的订单）
     */
    private List<DueBack> dueBackList;

    /**
     * 月度欠费
     */
    private List<Arrearage> arrearageList;

    /**
     * 余额（押金+预缴款）
     */
    private BalanceVo balanceVo;

    /**
     * 订单未缴
     */
    private List<Unpaid> unpaidList;

}
