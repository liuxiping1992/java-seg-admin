package com.seg.sapRFC.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.sapRFC.aspect.OperationCrmlog;
import com.seg.sapRFC.model.dto.ApikeyDTO;
import com.seg.sapRFC.model.dto.ApikeySearchDTO;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import com.seg.sapRFC.model.vo.ApikeyVO;
import com.seg.sapRFC.serviceDebug.ApikeyDebugService;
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
 * @since 2024-05-07
 */
@Api(tags = "【测试ApiKey】")
@RestController
@RequestMapping("/sapInterface/apikeyDebug")
public class ApikeyDebugController {
    @Resource
    private ApikeyDebugService apikeyDebugService;

    @OperationCrmlog(description = "【测试ApiKey】-根据apikey获取")
    @ApiOperation(value = "根据apikey获取")
    @GetMapping("/findByApiKey")
    public Result<ApikeyVO> findByApiKey(@RequestParam("apikey") String apikey ) {
        return Result.success(apikeyDebugService.findByApiKey(apikey));
    }

    @OperationCrmlog(description = "【测试ApiKey】-查询清单")
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<ApikeyVO>> findList(ApikeySearchDTO apikeySearchDTO) {
        return Result.success(apikeyDebugService.findList(apikeySearchDTO));
    }

    @OperationCrmlog(description = "【测试ApiKey】-查询分页")
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<ApikeyVO>> findPage(IPageNumDTO iPageNumDTO, ApikeySearchDTO apikeySearchDTO) {
        return Result.success(apikeyDebugService.findPage(iPageNumDTO, apikeySearchDTO));
    }

    @OperationCrmlog(description = "【测试ApiKey】-创建APIKEY")
    @ApiOperation(value = "创建APIKEY")
    @PostMapping("/save")
    public Result<ApikeyVO> save(@RequestBody ApikeyDTO apikeyDTO) {
        return Result.success(apikeyDebugService.save(apikeyDTO));
    }

    @OperationCrmlog(description = "【测试ApiKey】-根据keyName删除")
    @ApiOperation(value = "根据keyName删除")
    @PostMapping("/deleteByKeyNameList")
    public Result<Boolean> deleteByKeyNameList(@RequestBody List<String> keyNameList) {
        return Result.success(apikeyDebugService.deleteByKeyNameList(keyNameList));
    }
    
    







}