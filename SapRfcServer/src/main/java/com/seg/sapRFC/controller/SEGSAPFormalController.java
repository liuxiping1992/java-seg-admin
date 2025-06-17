package com.seg.sapRFC.controller;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.seg.sapRFC.aspect.OperationCrmlog;
import com.seg.sapRFC.model.dto.SAPFunctionDto;
import com.seg.model.response.Result;
import com.seg.sapRFC.serviceFormal.ISEGSAPFormalService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Api(tags = "【正式SAP Interface】")
@RestController
@RequestMapping("/sapInterface/segFormal")
public class SEGSAPFormalController {

    @Resource
    private ISEGSAPFormalService isegsapFormalService;


    @OperationCrmlog(description = "【正式SAP Interface】-获得SAP接口测试信息")
    @ApiOperation(value = "获得SAP接口测试信息")
    @GetMapping("/getSAPInterfaceDebugInfo")
    public Result<JSONObject> getSAPInterfaceDebugInfo() {
        return Result.success(isegsapFormalService.getSAPInterfaceDebugInfo());
    }


    @OperationCrmlog(description = "【正式SAP Interface】-执行SAP任意方法")
    @ApiOperation(value = "执行SAP任意方法")
    @PostMapping("/doAnyFunction")
    public Result<JSONObject> doAnyFunction(@RequestBody SAPFunctionDto sapFunctionDto) {
        return Result.success(isegsapFormalService.doAnyFunction(sapFunctionDto));
    }

    @OperationCrmlog(description = "【正式SAP Interface】-查找SAP中的RFC到本地")
    @ApiOperation(value = "查找SAP中的RFC到本地")
    @GetMapping("/upSapFunction")
    public Result<Boolean> upSapFunction() {
        return Result.success(isegsapFormalService.upSapFunction());
    }

    @OperationCrmlog(description = "【正式SAP Interface】-获得SAP系统信息")
    @ApiOperation(value = "获得SAP系统信息")
    @GetMapping("/getSAPSystemInfo")
    public Result<JSONObject> getSAPSystemInfo() {
        return Result.success(isegsapFormalService.getSAPSystemInfo());
    }


    @OperationCrmlog(description = "【正式SAP Interface】-查找SAP中的RFC")
    @ApiOperation(value = "查找SAP中的RFC")
    @GetMapping("/searchFunction")
    public Result<JSONObject> searchFunction(@RequestParam("groupName") String groupName, @RequestParam("functionName") String functionName ) {
        JSONArray searchResult = isegsapFormalService.searchFunction(groupName, functionName);
        return Result.success(JSONUtil.createObj().set("searchResult", searchResult).set("size", searchResult.size()));
    }

    @OperationCrmlog(description = "【正式SAP Interface】-查找SAP中的RFC,并获得PARAM")
    @ApiOperation(value = "查找SAP中的RFC,并获得PARAM")
    @GetMapping("/searchFunctionAndParam")
    public Result<JSONObject> searchFunctionAndParam(@RequestParam("groupName") String groupName, @RequestParam("functionName") String functionName ) {
        JSONArray searchResult = isegsapFormalService.searchFunctionAndParam(groupName, functionName);
        return Result.success(JSONUtil.createObj().set("searchResult", searchResult).set("size", searchResult.size()));
    }


    @OperationCrmlog(description = "【正式SAP Interface】-获取SAP任意方法的出入参")
    @ApiOperation(value = "获取SAP任意方法的出入参")
    @GetMapping("/getAnyFunctionInOut")
    public Result<JSONObject> getAnyFunction(@RequestParam("functionName") String functionName ) {
        return Result.success(isegsapFormalService.getAnyFunctionInOut(functionName));
    }


    @OperationCrmlog(description = "【正式SAP Interface】-从sap中,查询PVB库存")
    @ApiOperation(value = "从sap中,查询PVB库存")
    @GetMapping("/getPVBStock")
    public Result<JSONObject> getPVBStock(@RequestParam("pvbCode") String pvbCode ) {
        return Result.success(isegsapFormalService.getPVBStock(pvbCode));
    }


    @OperationCrmlog(description = "【正式SAP Interface】-从sap中,查询BOM")
    @ApiOperation(value = "从sap中,查询BOM")
    @GetMapping("/getBOM")
    public Result<JSONObject> getBOM(@RequestParam("plant") String plant, @RequestParam("material") String material) {
        return Result.success(isegsapFormalService.getBOM(plant, material));
    }


    @OperationCrmlog(description = "【正式SAP Interface】-从sap中,查询看板主数据")
    @ApiOperation(value = "从sap中,查询看板主数据")
    @GetMapping("/getKANBAN")
    public Result<JSONObject> getKANBAN(@RequestParam("plant") String plant) {
        return Result.success(isegsapFormalService.getKANBAN(plant));
    }




}
