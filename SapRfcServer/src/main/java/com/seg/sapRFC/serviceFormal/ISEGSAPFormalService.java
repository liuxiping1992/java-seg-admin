package com.seg.sapRFC.serviceFormal;


import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.seg.sapRFC.model.dto.SAPFunctionDto;

public interface ISEGSAPFormalService {

    /** 获得SAP接口测试信息 **/
    JSONObject getSAPInterfaceDebugInfo();

    /** 执行SAP任意方法 **/
    JSONObject doAnyFunction(SAPFunctionDto sapFunctionDto);

    /** 查找SAP中的RFC到本地 **/
    boolean upSapFunction();

    /** 获得SAP系统信息 **/
    JSONObject getSAPSystemInfo();

    /** 获得登入信息 **/
    JSONObject getLoginInfo();

    /** 查找SAP中的RFC **/
    JSONArray searchFunction(String groupName, String functionName);

    /** 查找SAP中的RFC,并获得PARAM **/
    JSONArray searchFunctionAndParam(String groupName, String functionName);

    /*获取SAP任意方法的出入参*/
    JSONObject getAnyFunctionInOut(String functionName);

    /*从sap中，查询PVB库存*/
    JSONObject getPVBStock(String pvbCode);

    /*从sap中，查询BOM*/
    JSONObject getBOM(String plant, String material);

    /*从sap中，查询看板主数据*/
    JSONObject getKANBAN(String plant);
}
