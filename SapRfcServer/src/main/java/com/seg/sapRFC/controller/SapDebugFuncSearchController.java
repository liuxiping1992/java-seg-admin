package com.seg.sapRFC.controller;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.sapRFC.aspect.OperationCrmlog;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.sapRFC.model.dto.SapFuncSearchDTO;
import com.seg.sapRFC.model.dto.SapFuncSearchSearchDTO;
import com.seg.model.response.Result;
import com.seg.sapRFC.model.vo.SapFuncSearchVO;
import com.seg.sapRFC.serviceDebug.SapDebugFuncSearchService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;


/**
 * <p>
 *  controller
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-09
 */
@Api(tags = "【测试SAP同步到本地的RFC】")
@RestController
@RequestMapping("/sapInterface/sapDebugFuncSearch")
public class SapDebugFuncSearchController {
    @Resource
    private SapDebugFuncSearchService sapDebugFuncSearchService;

    @OperationCrmlog(description = "【测试SAP同步到本地的RFC】-查询一个")
    @ApiOperation(value = "查询一个")
    @GetMapping("/findOne")
    public Result<SapFuncSearchVO> findOne(SapFuncSearchSearchDTO sapFuncSearchSearchDTO) {
        return Result.success(sapDebugFuncSearchService.findOne(sapFuncSearchSearchDTO));
    }

    @OperationCrmlog(description = "【测试SAP同步到本地的RFC】-查询清单")
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<SapFuncSearchVO>> findList(SapFuncSearchSearchDTO sapFuncSearchSearchDTO) {
        return Result.success(sapDebugFuncSearchService.findList(sapFuncSearchSearchDTO));
    }

    @OperationCrmlog(description = "【测试SAP同步到本地的RFC】-查询分页")
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<SapFuncSearchVO>> findPage(IPageNumDTO iPageNumDTO, SapFuncSearchSearchDTO sapFuncSearchSearchDTO) {
        return Result.success(sapDebugFuncSearchService.findPage(iPageNumDTO, sapFuncSearchSearchDTO));
    }

    @OperationCrmlog(description = "【测试SAP同步到本地的RFC】-批量新增或者更新")
    @ApiOperation(value = "批量新增或者更新")
    @PostMapping("/saveOrUpdateList")
    public Result<Boolean> saveOrUpdateList(@RequestBody List<SapFuncSearchDTO> sapFuncSearchDTOList) {
        return Result.success(sapDebugFuncSearchService.saveOrUpdateList(sapFuncSearchDTOList));
    }

    @OperationCrmlog(description = "【测试SAP同步到本地的RFC】-根据ids删除")
    @ApiOperation(value = "根据ids，删除")
    @PostMapping("/deleteByID")
    public Result<Boolean> deleteByID(@RequestBody List<String> ids) {
        return Result.success(sapDebugFuncSearchService.deleteByID(ids));
    }



    @OperationCrmlog(description = "【测试SAP同步到本地的RFC】-获取方法的出入参")
    @ApiOperation(value = "获取方法的出入参")
    @GetMapping("/getFunctionInOut")
    public Result<JSONObject> getFunctionInOut(@RequestParam("functionName") String functionName ) {
        return Result.success(sapDebugFuncSearchService.getFunctionInOut(functionName));
    }







}