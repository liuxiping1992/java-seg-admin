package com.seg.callMaterial.constant;

public class CallKanbanConstant {
    // 叫料方式 1.程序 2.手动
    public static final int CALL_TYPE_PROGRAM = 1;
    public static final int CALL_TYPE_MANUAL = 2;

    // 状态 1.等待叫料 2.叫料中 3.叫料成功 4.叫料失败 5.取消
    public static final int STATE_WAITING = 1;
    public static final int STATE_CALLING = 2;
    public static final int STATE_SUCCEED = 3;
    public static final int STATE_FAILED = 4;
    public static final int STATE_CANCEL = 5;
}
