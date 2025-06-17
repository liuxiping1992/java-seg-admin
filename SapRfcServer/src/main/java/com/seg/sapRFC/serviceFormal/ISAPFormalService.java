package com.seg.sapRFC.serviceFormal;


import cn.hutool.json.JSONObject;
import com.seg.sapRFC.model.dto.SAPFunctionDto;

public interface ISAPFormalService {

    /*执行任意方法*/
    JSONObject doAnyFunctionNeedApiKey(SAPFunctionDto sapFunctionDto);
    JSONObject doAnyFunction(SAPFunctionDto sapFunctionDto);

    /*获取SAP任意方法的出入参*/
    JSONObject getAnyFunctionInOut(String functionName);
}
