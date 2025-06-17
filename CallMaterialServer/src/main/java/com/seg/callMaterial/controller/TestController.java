package com.seg.callMaterial.controller;

import cn.hutool.json.JSONObject;
import com.seg.model.response.Result;
import com.seg.callMaterial.service.ITestService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Api(tags = "【测试】")
@RestController
@RequestMapping("/callMaterial/test")
public class TestController {

    @Resource
    private ITestService testService;

    @ApiOperation(value = "测试")
    @GetMapping("/getTest")
    public Result<Boolean> getTest() {
        return Result.success(testService.getTest());
    }

    @ApiOperation(value = "测试BOM,连接SAP-RFC-SERVICE")
    @GetMapping("/testBOMbySAPRFCSERVICE")
    public Result<JSONObject> testBOMbySAPRFCSERVICE() {
        return Result.success(testService.testBOMbySAPRFCSERVICE());
    }

    @ApiOperation(value = "测试PVB,连接SAP-RFC-SERVICE")
    @GetMapping("/testPVBbySAPRFCSERVICE")
    public Result<JSONObject> testPVBbySAPRFCSERVICE() {
        return Result.success(testService.testPVBbySAPRFCSERVICE());
    }

    @ApiOperation(value = "测试KANBAN,连接SAP-RFC-SERVICE")
    @GetMapping("/testKANBANbySAPRFCSERVICE")
    public Result<JSONObject> testKANBANbySAPRFCSERVICE() {
        return Result.success(testService.testKANBANbySAPRFCSERVICE());
    }

}
