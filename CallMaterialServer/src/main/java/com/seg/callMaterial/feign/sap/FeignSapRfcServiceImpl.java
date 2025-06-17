package com.seg.callMaterial.feign.sap;

import cn.hutool.json.JSONObject;
import com.seg.sapRFC.model.dto.SAPFunctionDto;
import com.seg.model.response.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

@Service
public class FeignSapRfcServiceImpl implements FeignSapRfcService{

    private static final Logger sapRfcLogger = LoggerFactory.getLogger("SAP_RFC_LOGGER");
    @Value("${sap-file.sapRfcServer.apiKey}")
    private String apikey;
    @Resource
    private SapRfcServiceFeign sapRfcServiceFeign;

    @Override
    public JSONObject doAnyFunction(SAPFunctionDto sapFunctionDto) {
        Result<JSONObject> result = sapRfcServiceFeign.doAnyFunction(apikey, sapFunctionDto);
        String code = result.getCode();
        if( !code.equals(Result.Status.OK.getCode())){
            sapRfcLogger.error("SAP-RFC-SERVICE执行反馈。msg={}", result.getMsg());
            return null;
        }else{
            return result.getData();
        }
    }

    @Override
    public JSONObject getAnyFunctionInOut(String functionName) {
        Result<JSONObject> result = sapRfcServiceFeign.getAnyFunction(apikey, functionName);
        String code = result.getCode();
        if( !code.equals(Result.Status.OK.getCode())){
            sapRfcLogger.error("SAP-RFC-SERVICE执行反馈。msg={}", result.getMsg());
            return null;
        }else{
            return result.getData();
        }
    }


}
