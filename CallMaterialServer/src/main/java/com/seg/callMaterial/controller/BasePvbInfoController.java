package com.seg.callMaterial.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.aspect.OperationCrmlog;
import com.seg.callMaterial.model.dto.BasePvbInfoDTO;
import com.seg.callMaterial.model.dto.BasePvbInfoSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import com.seg.callMaterial.model.vo.BasePvbInfoVO;
import com.seg.callMaterial.model.vo.ValueLablelVO;
import com.seg.callMaterial.service.BasePvbInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import javax.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


/**
 * <p>
 * PVB基础信息 controller
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-25
 */
@Api(tags = "【PVB基础信息】")
@RestController
@RequestMapping("/callMaterial/basePvbInfo")
public class BasePvbInfoController {
    @Resource
    private BasePvbInfoService basePvbInfoService;

    @OperationCrmlog(description = "【PVB基础信息】-查询一个", saveResultValue = false)
    @ApiOperation(value = "查询一个")
    @GetMapping("/findOne")
    public Result<BasePvbInfoVO> findOne(BasePvbInfoSearchDTO basePvbInfoSearchDTO) {
        return Result.success(basePvbInfoService.findOne(basePvbInfoSearchDTO));
    }

    @OperationCrmlog(description = "【PVB基础信息】-查询清单", saveResultValue = false)
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<BasePvbInfoVO>> findList(BasePvbInfoSearchDTO basePvbInfoSearchDTO) {
        return Result.success(basePvbInfoService.findList(basePvbInfoSearchDTO));
    }

    @OperationCrmlog(description = "【PVB基础信息】-查询分页", saveResultValue = false)
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<BasePvbInfoVO>> findPage(IPageNumDTO iPageNumDTO, BasePvbInfoSearchDTO basePvbInfoSearchDTO) {
        return Result.success(basePvbInfoService.findPage(iPageNumDTO, basePvbInfoSearchDTO));
    }

    @OperationCrmlog(description = "【PVB基础信息】-批量新增或者更新", saveResultValue = false)
    @ApiOperation(value = "批量新增或者更新")
    @PostMapping("/saveOrUpdateList")
    public Result<Boolean> saveOrUpdateList(@RequestBody List<BasePvbInfoDTO> basePvbInfoDTOList) {
        return Result.success(basePvbInfoService.saveOrUpdateList(basePvbInfoDTOList));
    }

    @OperationCrmlog(description = "【PVB基础信息】-根据PVB代码删除", saveResultValue = false)
    @ApiOperation(value = "根据PVB代码删除")
    @PostMapping("/deleteByPvbCode")
    public Result<Integer> deleteByPvbCode(@RequestBody List<String> pvbCodes) {
        return Result.success(basePvbInfoService.deleteByPvbCode(pvbCodes));
    }

    @OperationCrmlog(description = "【PVB基础信息】-Excel导入", saveResultValue = false)
    @ApiOperation(value = "Excel导入,mode:insert(新增),covering(覆盖)")
    @PostMapping("/importExcel/{mode}")
    public Result<Boolean> importExcel(MultipartFile file, @PathVariable String mode) throws IOException {
        return Result.success(basePvbInfoService.importExcel(file, mode));
    }

    @OperationCrmlog(description = "【PVB基础信息】-Excel导出", saveResultValue = false)
    @ApiOperation(value = "Excel导出")
    @GetMapping("/exportExcel")
    public Result<Boolean> exportExcel(HttpServletResponse response) throws Exception {
        basePvbInfoService.exportExcel(response);
        return Result.success(true);
    }

    @OperationCrmlog(description = "【PVB基础信息】-获得LineCode的ValueLablel", saveResultValue = false)
    @ApiOperation(value = "获得LineCode的ValueLablel")
    @GetMapping("/getLineCodeLablelVO")
    public Result<List<ValueLablelVO>> getLineCodeLablelVO() {
        return Result.success(basePvbInfoService.getLineCodeLabelVO());
    }

    @OperationCrmlog(description = "【PVB基础信息】-通过LoginUserId获得LineCode的ValueLablel", saveResultValue = false)
    @ApiOperation(value = "通过LoginUserId获得LineCode的ValueLablel")
    @GetMapping("/getLineCodeLablelVOByLoginUserId")
    public Result<List<ValueLablelVO>> getLineCodeLablelVOByLoginUserId() {
        return Result.success(basePvbInfoService.getLineCodeLablelVOByLoginUserId());
    }

    @OperationCrmlog(description = "【PVB基础信息】-获得PvbCode的ValueLablel", saveResultValue = false)
    @ApiOperation(value = "获得PvbCode的ValueLablel")
    @GetMapping("/getPvbCodeLablelVO")
    public Result<List<ValueLablelVO>> getPvbCodeLablelVO() {
        return Result.success(basePvbInfoService.getPvbCodeLabelVO());
    }

    @OperationCrmlog(description = "【PVB基础信息】-获得产线和总成的ValueLablel", saveResultValue = false)
    @ApiOperation(value = "获得产线和总成的ValueLablel")
    @GetMapping("/getLineCodeMaterialLableVO")
    public Result<List<ValueLablelVO>> getLineCodeMaterialLableVO() {
        return Result.success(basePvbInfoService.getLineCodeMaterialLabelVO());
    }

    @OperationCrmlog(description = "【PVB基础信息】-ByLineCode获得产线和总成的ValueLablel", saveResultValue = false)
    @ApiOperation(value = "ByLineCode获得产线和总成的ValueLablel")
    @GetMapping("/getLineCodeMaterialLableVOByLineCode/{lineCode}")
    public Result<List<ValueLablelVO>> getLineCodeMaterialLableVOByLineCode(@PathVariable String lineCode) {
        return Result.success(basePvbInfoService.getLineCodeMaterialLableVOByLineCode(lineCode));
    }

    @OperationCrmlog(description = "【PVB基础信息】-班长获得产线和总成的ValueLablel", saveResultValue = false)
    @ApiOperation(value = "班长获得产线和总成的ValueLablel")
    @GetMapping("/getShiftLineCodeMaterialLableVO")
    public Result<List<ValueLablelVO>> getShiftLineCodeMaterialLabelVO() {
        return Result.success(basePvbInfoService.getShiftLineCodeMaterialLabelVO());
    }


}