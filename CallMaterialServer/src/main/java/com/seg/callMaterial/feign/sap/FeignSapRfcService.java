package com.seg.callMaterial.feign.sap;

import cn.hutool.json.JSONObject;
import com.seg.sapRFC.model.dto.SAPFunctionDto;

public interface FeignSapRfcService {

    JSONObject doAnyFunction(SAPFunctionDto sapFunctionDto);

    JSONObject getAnyFunctionInOut(String functionName);
}
