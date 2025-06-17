package com.seg.sapRFC.serviceDebug.impl;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.sap.conn.jco.*;
import com.seg.sapRFC.aspect.SAPDebugRFCCrmlog;
import com.seg.sapRFC.model.dto.SAPFunctionDto;
import com.seg.sapRFC.runner.RfcDebugRunner;
import com.seg.sapRFC.serviceDebug.ISAPDebugService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;


@Service
@DS("sapRfcServer")
public class SAPDebugServiceImpl implements ISAPDebugService {

    @Resource
    private RfcDebugRunner rfcDebugRunner;


    /*执行任意方法*/
    @SAPDebugRFCCrmlog(description = "doAnyFunction", saveResultValue = true)
    @Override
    public JSONObject doAnyFunctionNeedApiKey(SAPFunctionDto sapFunctionDto) {
        return this.doAnyFunction(sapFunctionDto);
    }

    /*执行任意方法*/
    @Override
    public JSONObject doAnyFunction(SAPFunctionDto sapFunctionDto) {
        System.out.println(System.currentTimeMillis()+":执行");
        // Map<String, Object> responseMap = new HashMap<>();
        try {
            String functionName = sapFunctionDto.getFunctionName();
            Map<String, String> inputParamMap = sapFunctionDto.getInputParamMap();
            Map<String, Map<String, String>> inputTableMap = sapFunctionDto.getInputTableMap();
            // List<String> outputParamNameList = sapFunctionDto.getOutputParamNameList();
            // Map<String, List<String>> outputTableMap = sapFunctionDto.getOutputTableMap();

            JCoDestination segSAP = rfcDebugRunner.getDestination();
            JCoFunction function = rfcDebugRunner.getFunction(segSAP,functionName);
            JCoParameterList importParameterList = function.getImportParameterList();
            if(inputParamMap!=null){
                setNormalInput(inputParamMap, importParameterList);
            }
            JCoParameterList tableParameterList = function.getTableParameterList();
            if(inputTableMap!=null){
                setTableInput(inputTableMap, tableParameterList);
            }
            function.execute(segSAP);
            String xmlStr = function.toXML();
            System.out.println(System.currentTimeMillis()+":执行完成");
            return JSONUtil.parseFromXml(xmlStr);
        } catch (JCoException e) {
            System.out.println(System.currentTimeMillis()+":执行错误");
            return JSONUtil.createObj()
                    .set("MessageText",e.getMessageText())
                    .set("Message",e.getMessage());
        }
    }

    @Override
    public JSONObject getAnyFunctionInOut(String functionName) {
        JSONObject jsonObject = JSONUtil.createObj();
        try {
            JCoDestination segSAP = rfcDebugRunner.getDestination();
            JCoFunction function = rfcDebugRunner.getFunction(segSAP,functionName);

            JCoParameterList importParameterList = function.getImportParameterList();
            if(importParameterList != null){
                String metaData = importParameterList.getListMetaData().toString();
                String[] metaDataList = metaData.split("\r\n");
                jsonObject.set("INPUT", metaDataList);
            }
            JCoParameterList tableParameterList = function.getTableParameterList();
            if(tableParameterList != null){
                JCoParameterFieldIterator jCoParameterFieldIterator = tableParameterList.getParameterFieldIterator();

                JSONObject inputTableMap = JSONUtil.createObj();
                int i = 0;
                while(jCoParameterFieldIterator.hasNextField()){
                    JCoParameterField jCoParameterField =jCoParameterFieldIterator.nextParameterField();
                    String temp = jCoParameterField.getRecordMetaData().toString();
                    String[] splits = temp.split("\r\n");
                    i = i +1;
                    inputTableMap.set(""+i,splits);
                }
                jsonObject.set("OUTPUT", inputTableMap);
            }
        } catch (JCoException e) {
            jsonObject.set("MessageText", e.getMessageText());
            jsonObject.set("Message", e.getMessage());
        }
        return jsonObject;
    }


    private void setNormalInput(Map<String, String> inputParamMap, JCoParameterList importParameterList) {
        Set<String> inputParamNameSet = inputParamMap.keySet();
        for (String inputParamName : inputParamNameSet) {
            if (StringUtils.isNotEmpty(inputParamName)) {
                importParameterList.setValue(inputParamName, inputParamMap.get(inputParamName));
            }
        }
    }

    public void setTableInput(Map<String, Map<String, String>> inputTableMap, JCoParameterList tableParameterList) {
        int index = 0;
        Set<String> tableNameSet = inputTableMap.keySet();
        for (String tableName : tableNameSet) {
            JCoTable table = tableParameterList.getTable(tableName);

            //JCoRecordMeataData是结构或表的元数据。每个元素描述结构或表的一个字段。
            JCoRecordMetaData  tableMeta = table.getRecordMetaData();
            for (int i = 0; i < tableMeta.getFieldCount(); i++){
                System.out.print(
                        String.format("%s\t", tableMeta.getName(i))
                );
            }

            table.appendRow();
            table.setRow(index);
            index++;
            Map<String, String> paramMap = inputTableMap.get(tableName);
            Set<String> paramNameSet = paramMap.keySet();
            for (String paramName : paramNameSet) {
                table.setValue(paramName, paramMap.get(paramName));
            }
        }
    }

    public void setNormalOutput(Map<String, Object> result, List<String> outputParamNameList, JCoFunction function) {
        JCoParameterList exportParameterList = function.getExportParameterList();
        Map<String, String> responseOutputParamMap = new HashMap<>();
        if (outputParamNameList.isEmpty()) {
            for (JCoField jCoField : exportParameterList) {
                responseOutputParamMap.put(jCoField.getName(), jCoField.getValue().toString());
            }
        } else {
            for (String outputParamName : outputParamNameList) {
                responseOutputParamMap.put(outputParamName, exportParameterList.getString(outputParamName));
            }
        }
        result.put("responseOutputParamMap", responseOutputParamMap);
    }

    public void setTableOutput(Map<String, Object> result, Map<String, List<String>> outputTableMap, JCoFunction function) {
        JCoParameterList tableParameterList = function.getTableParameterList();
        Map<String, List<Map<String, String>>> responseOutputParamMap = new HashMap<>();
        List<Map<String, String>> responseOutputParamMapList = new ArrayList<>();
        if (outputTableMap != null) {
            for (String outputTableName : outputTableMap.keySet()) {
                JCoTable table = tableParameterList.getTable(outputTableName);
                List<String> outputParamNameList = outputTableMap.get(outputTableName);
                for (int i = 0; i < table.getNumRows(); i++) {
                    Map<String, String> outputParamMap = new HashMap<>();
                    table.setRow(i);
                    if (outputParamNameList.isEmpty()) {
                        for (JCoField jCoField : table) {
                            outputParamMap.put(jCoField.getName(), jCoField.getValue().toString());
                        }
                    } else {
                        for (String outputParamName : outputParamNameList) {
                            outputParamMap.put(outputParamName, table.getString(outputParamName));
                        }
                    }
                    responseOutputParamMapList.add(outputParamMap);
                }
                responseOutputParamMap.put(outputTableName, responseOutputParamMapList);
            }
        }
        result.put("responseOutputTableMap", responseOutputParamMap);
    }

















}
