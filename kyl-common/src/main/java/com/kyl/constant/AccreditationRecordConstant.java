package com.kyl.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum AccreditationRecordConstant {
    /*
        审核状态
        1. 通过
        2. 拒绝
        3. 驳回
        4. 撤回
        5. 撤销
     */
    AUDIT_STATUS_PASS(1,"通过"),
    AUDIT_STATUS_REJECT(2,"拒绝"),
    AUDIT_STATUS_DISAPPROVE(3,"驳回"),
    AUDIT_STATUS_WITHDRAWS(4,"撤回"),
    AUDIT_STATUS_CANCEL(5,"撤销"),
    /*
        记录类型
        1. 退住
        2. 请假
        3. 入住
     */
    RECORD_TYPE_CHECK_OUT(1,"退住"),
    RECORD_TYPE_LEAVE(2,"请假"),
    RECORD_TYPE_CHECK_IN(3,"入住"),
    /*
        处理类型
        0. 已审批
        1. 已处理
     */
    RECORD_HANDLE_TYPE_AUDIT(0,"已审批"),
    RECORD_HANDLE_TYPE_PROCESSED(1,"已处理");

    public int code;
    public String msg;
}
