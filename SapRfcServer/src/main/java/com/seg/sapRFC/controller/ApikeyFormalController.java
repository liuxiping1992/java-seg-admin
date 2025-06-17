package com.seg.sapRFC.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.sapRFC.aspect.OperationCrmlog;
import com.seg.sapRFC.model.dto.ApikeyDTO;
import com.seg.sapRFC.model.dto.ApikeySearchDTO;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import com.seg.sapRFC.model.vo.ApikeyVO;
import com.seg.sapRFC.serviceFormal.ApikeyFormalService;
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
@Api(tags = "【正式ApiKey】")
@RestController
@RequestMapping("/sapInterface/apikeyFormal")
public class ApikeyFormalController {
    @Resource
    private ApikeyFormalService apikeyFormalService;

    @OperationCrmlog(description = "【正式ApiKey】-根据apikey获取")
    @ApiOperation(value = "根据apikey获取")
    @GetMapping("/findByApiKey")
    public Result<ApikeyVO> findByApiKey(@RequestParam("apikey") String apikey ) {
        return Result.success(apikeyFormalService.findByApiKey(apikey));
    }

    @OperationCrmlog(description = "【正式ApiKey】-查询清单")
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<ApikeyVO>> findList(ApikeySearchDTO apikeySearchDTO) {
        return Result.success(apikeyFormalService.findList(apikeySearchDTO));
    }

    @OperationCrmlog(description = "【正式ApiKey】-查询分页")
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<ApikeyVO>> findPage(IPageNumDTO iPageNumDTO, ApikeySearchDTO apikeySearchDTO) {
        return Result.success(apikeyFormalService.findPage(iPageNumDTO, apikeySearchDTO));
    }

    @OperationCrmlog(description = "【正式ApiKey】-创建APIKEY")
    @ApiOperation(value = "创建APIKEY")
    @PostMapping("/save")
    public Result<ApikeyVO> save(@RequestBody ApikeyDTO apikeyDTO) {
        return Result.success(apikeyFormalService.save(apikeyDTO));
    }

    @OperationCrmlog(description = "【正式ApiKey】-根据keyName删除")
    @ApiOperation(value = "根据keyName删除")
    @PostMapping("/deleteByKeyNameList")
    public Result<Boolean> deleteByKeyNameList(@RequestBody List<String> keyNameList) {
        return Result.success(apikeyFormalService.deleteByKeyNameList(keyNameList));
    }
    
    







}