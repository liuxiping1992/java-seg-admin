package com.seg.sapRFC.serviceDebug.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.seg.sapRFC.entity.SapDebugFuncSearchDO;
import com.seg.sapRFC.model.dto.SAPFunctionDto;
import com.seg.sapRFC.serviceDebug.ISAPDebugService;
import com.seg.sapRFC.serviceDebug.ISEGSAPDebugService;
import com.seg.sapRFC.serviceDebug.SapDebugFuncSearchService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;


@Service
@DS("sapRfcServer")
public class SEGSAPDebugServiceImpl implements ISEGSAPDebugService {

    @Resource
    private ISAPDebugService iSAPDebugService;

    @Resource
    private SapDebugFuncSearchService sapDebugFuncSearchService;




    /** 获得SAP接口测试信息 **/
    @Override
    public JSONObject getSAPInterfaceDebugInfo() {
        /** sapSystemInfo **/
        JSONObject temp1 = getLoginInfo();
        String host = temp1.getByPath("KALE_DATA_GET.OUTPUT.ELOGONDATA.HOST", String.class);
        String uName = temp1.getByPath("KALE_DATA_GET.OUTPUT.ELOGONDATA.UNAME", String.class);
        JSONObject sapSystemInfo = JSONUtil.createObj()
                .set("sapSystem", host)
                .set("sapUserName", uName);

        return JSONUtil.createObj()
                .set("sapSystemInfo", sapSystemInfo);
    }

    /** 执行SAP任意方法 **/
    @Override
    public JSONObject doAnyFunction(SAPFunctionDto sapFunctionDto) {
        return iSAPDebugService.doAnyFunctionNeedApiKey(sapFunctionDto);
    }

    @Override
    public boolean upSapFunction() {
        JSONObject tempJSONObject = iSAPDebugService.doAnyFunction(SAPFunctionDto.builder()
                .functionName("RFC_FUNCTION_SEARCH")
                .inputParamMap(MapUtil.builder(new HashMap<String, String>())
                        .put("GROUPNAME", "*")
                        .put("FUNCNAME", "*")
                        .build())
                .build());
        JSONArray jsonArray = JSONUtil.createArray();
        try {
            jsonArray = tempJSONObject.getByPath("RFC_FUNCTION_SEARCH.TABLES.FUNCTIONS.item", JSONArray.class);
        }catch (Exception e){
            JSONObject j = tempJSONObject.getByPath("RFC_FUNCTION_SEARCH.TABLES.FUNCTIONS.item", JSONObject.class);
            jsonArray.add(j);
        }

        List<SapDebugFuncSearchDO> sapDebugFuncSearchDOList = new ArrayList<>();
        Iterator<Object> it= jsonArray.iterator();
        while(it.hasNext()){
            JSONObject jsonObject = (JSONObject) it.next();
            String host = jsonObject.getByPath("HOST", String.class);
            String appl = jsonObject.getByPath("APPL", String.class);
            String stext = jsonObject.getByPath("STEXT", String.class);
            String groupName = jsonObject.getByPath("GROUPNAME", String.class);
            String funcname = jsonObject.getByPath("FUNCNAME", String.class);

            SapDebugFuncSearchDO funcSearchDO = new SapDebugFuncSearchDO();
            funcSearchDO.setHost(host);
            funcSearchDO.setAppl(appl);
            funcSearchDO.setStext(stext);
            funcSearchDO.setGroupName(groupName);
            funcSearchDO.setFuncname(funcname);
            funcSearchDO.setCreateTime(new Date());
            funcSearchDO.setUpdateTime(new Date());
            sapDebugFuncSearchDOList.add(funcSearchDO);
        }
        return sapDebugFuncSearchService.syncData(sapDebugFuncSearchDOList);
    }

    /** 获得SAP系统信息 **/
    @Override
    public JSONObject getSAPSystemInfo(){
        JSONObject jsonObject = iSAPDebugService.doAnyFunction(SAPFunctionDto.builder()
                .functionName("RFC_SYSTEM_INFO")
                .build());
        return jsonObject;
    }

    /** 获得登入信息 **/
    @Override
    public JSONObject getLoginInfo(){
        JSONObject jsonObject = iSAPDebugService.doAnyFunction(SAPFunctionDto.builder()
                .functionName("KALE_DATA_GET")
                .build());
        return jsonObject;
    }

    /** 查找SAP中的RFC **/
    @Override
    public JSONArray searchFunction(String groupName, String functionName) {
        JSONObject tempJSONObject = iSAPDebugService.doAnyFunction(SAPFunctionDto.builder()
                .functionName("RFC_FUNCTION_SEARCH")
                .inputParamMap(MapUtil.builder(new HashMap<String, String>())
                        .put("GROUPNAME", groupName)
                        .put("FUNCNAME", functionName)
                        .build())
                .build());
        JSONArray jsonArray = JSONUtil.createArray();
        try {
            jsonArray = tempJSONObject.getByPath("RFC_FUNCTION_SEARCH.TABLES.FUNCTIONS.item", JSONArray.class);
        }catch (Exception e){
            JSONObject j = tempJSONObject.getByPath("RFC_FUNCTION_SEARCH.TABLES.FUNCTIONS.item", JSONObject.class);
            jsonArray.add(j);
        }
        // int size = jsonArray.size();
        JSONArray searchResult = JSONUtil.createArray();
        for (int i = 0; i < jsonArray.size(); i++) {
            JSONObject jsonObject = jsonArray.getJSONObject(i);
            searchResult.add(jsonObject);
        }
        return searchResult;
    }

    /** 查找SAP中的RFC,并获得PARAM **/
    @Override
    public JSONArray searchFunctionAndParam(String groupName, String functionName) {System.out.println(DateUtil.now()+" searchFunction groupName="+groupName+" functionName="+functionName);
        JSONObject tempJSONObject = iSAPDebugService.doAnyFunction(SAPFunctionDto.builder()
                .functionName("RFC_FUNCTION_SEARCH")
                .inputParamMap(MapUtil.builder(new HashMap<String, String>())
                        .put("GROUPNAME", groupName)
                        .put("FUNCNAME", functionName)
                        .build())
                .build());
        JSONArray jsonArray = JSONUtil.createArray();
        try {
            jsonArray = tempJSONObject.getByPath("RFC_FUNCTION_SEARCH.TABLES.FUNCTIONS.item", JSONArray.class);
        }catch (Exception e){
            JSONObject j = tempJSONObject.getByPath("RFC_FUNCTION_SEARCH.TABLES.FUNCTIONS.item", JSONObject.class);
            jsonArray.add(j);
        }
        int size = jsonArray.size();
        System.out.println(DateUtil.now()+" FUNCTIONS.size="+size);
        JSONArray searchResult = JSONUtil.createArray();
        for (int i = 0; i < jsonArray.size(); i++) {
            JSONObject jsonObject = jsonArray.getJSONObject(i);
            Object obj = jsonObject.get("FUNCNAME");
            String function = ObjectUtil.toString(obj);
            JSONObject inOutJSONObject = iSAPDebugService.getAnyFunctionInOut(function);
            jsonObject.putByPath("PARAM.INPUT", inOutJSONObject.get("INPUT"));
            jsonObject.putByPath("PARAM.OUTPUT", inOutJSONObject.get("OUTPUT"));
            searchResult.add(jsonObject);
            System.out.println(DateUtil.now()+" "+i+"/"+size);
        }
        return searchResult;
    }

    /*获取SAP任意方法的出入参*/
    @Override
    public JSONObject getAnyFunctionInOut(String functionName) {
        return iSAPDebugService.getAnyFunctionInOut(functionName);
    }

    /*从sap中，查询PVB库存*/
    @Override
    public JSONObject getPVBStock(String pvbCode) {
        return iSAPDebugService.doAnyFunction(SAPFunctionDto.builder()
                .functionName("ZKANBAN_PVB_STOCK_TRANSFER")
                .inputParamMap(MapUtil.builder(new HashMap<String, String>())
                        .put("STORGAE_BIN", pvbCode)
                        .build())
                .build());
    }

    @Override
    public JSONObject getBOM(String plant, String material) {
        return null;
    }

    @Override
    public JSONObject getKANBAN(String plant) {
        return null;
    }


}
