package com.seg.callMaterial.service.impl;

import cn.hutool.core.map.MapUtil;
import cn.hutool.json.JSONObject;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.seg.callMaterial.feign.sap.FeignSapRfcService;
import com.seg.callMaterial.service.ITestService;
import com.seg.sapRFC.model.dto.SAPFunctionDto;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;

@Service
@DS("callMaterialServer")
public class TestServiceImpl implements ITestService {

    @Resource
    private FeignSapRfcService feignSapRfcService;

    @Override
    public boolean getTest() {
        return true;
    }


    @Override
    public JSONObject testBOMbySAPRFCSERVICE() {
        return feignSapRfcService.doAnyFunction(SAPFunctionDto.builder()
                .functionName("ZKANBAN_BOM_TRANSFER")
                .inputParamMap(MapUtil.builder(new HashMap<String, String>())
                        .put("BOM_APPL", "PP01")
                        .put("MATERIAL", "0001261052")
                        .put("PLANT", "2571")
                        .build())
                .build());
    }


    @Override
    public JSONObject testPVBbySAPRFCSERVICE() {
        return feignSapRfcService.doAnyFunction(SAPFunctionDto.builder()
                .functionName("ZKANBAN_PVB_STOCK_TRANSFER")
                .inputParamMap(MapUtil.builder(new HashMap<String, String>())
                        .put("STORGAE_BIN", "PVB-ST11")
                        .build())
                .build());
    }


    @Override
    public JSONObject testKANBANbySAPRFCSERVICE() {
        return feignSapRfcService.doAnyFunction(SAPFunctionDto.builder()
                .functionName("ZKANBAN_BOARD_MASTER_TRANSFER")
                .inputParamMap(MapUtil.builder(new HashMap<String, String>())
                        .put("PLANT", "2571")
                        .build())
                .build());
    }




}
