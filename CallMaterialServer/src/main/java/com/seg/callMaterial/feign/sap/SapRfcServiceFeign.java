package com.seg.callMaterial.feign.sap;

import cn.hutool.json.JSONObject;
import com.seg.sapRFC.model.dto.SAPFunctionDto;
import com.seg.model.response.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(value = "sapRfcServer", path = "/sapInterface")
public interface SapRfcServiceFeign {

    /** 获得SAP系统信息 **/
    @RequestMapping(value = "/segFormal/doAnyFunction", method = RequestMethod.POST)
    Result<JSONObject> doAnyFunction(
            @RequestHeader("apiKey") String apiKey,
            @RequestBody SAPFunctionDto sapFunctionDto
    );

    /** 获取SAP任意方法的出入参 **/
    @RequestMapping(value = "/segFormal/getAnyFunctionInOut", method = RequestMethod.GET)
    Result<JSONObject> getAnyFunction(
            @RequestHeader("apiKey") String apiKey,
            @RequestParam("functionName") String functionName
    );

}
