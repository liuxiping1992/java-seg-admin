package com.seg.callMaterial.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.aspect.OperationCrmlog;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import javax.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import com.seg.callMaterial.service.PvbStocksService;
import com.seg.callMaterial.model.vo.PvbStocksVO;
import com.seg.callMaterial.model.dto.PvbStocksDTO;
import com.seg.callMaterial.model.dto.PvbStocksSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


/**
 * <p>
 * PVB库存信息 controller
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-25
 */
@Api(tags = "【PVB库存信息】")
@RestController
@RequestMapping("/callMaterial/pvbStocks")
public class PvbStocksController {
    @Resource
    private PvbStocksService pvbStocksService;

    @OperationCrmlog(description = "【PVB库存信息】-查询一个",saveResultValue = false)
    @ApiOperation(value = "查询一个")
    @GetMapping("/findOne")
    public Result<PvbStocksVO> findOne(PvbStocksSearchDTO pvbStocksSearchDTO) {
        return Result.success(pvbStocksService.findOne(pvbStocksSearchDTO));
    }

    @OperationCrmlog(description = "【PVB库存信息】-查询清单",saveResultValue = false)
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<PvbStocksVO>> findList(PvbStocksSearchDTO pvbStocksSearchDTO) {
        return Result.success(pvbStocksService.findList(pvbStocksSearchDTO));
    }

    @OperationCrmlog(description = "【PVB库存信息】-查询分页",saveResultValue = false)
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<PvbStocksVO>> findPage(IPageNumDTO iPageNumDTO, PvbStocksSearchDTO pvbStocksSearchDTO) {
        return Result.success(pvbStocksService.findPage(iPageNumDTO, pvbStocksSearchDTO));
    }

    @OperationCrmlog(description = "【PVB库存信息】-批量新增或者更新",saveResultValue = false)
    @ApiOperation(value = "批量新增或者更新")
    @PostMapping("/saveOrUpdateList")
    public Result<Boolean> saveOrUpdateList(@RequestBody List<PvbStocksDTO> pvbStocksDTOList) {
        return Result.success(pvbStocksService.saveOrUpdateList(pvbStocksDTOList));
    }

    @OperationCrmlog(description = "【PVB库存信息】-根据PVB代码和零件号码删除",saveResultValue = false)
    @ApiOperation(value = "根据PVB代码和零件号码删除")
    @PostMapping("/deleteByPvbCodeAndComponent")
    public Result<Boolean> deleteByPvbCodeAndComponent(@RequestBody List<PvbStocksDTO> pvbStocksDTOList) {
        return Result.success(pvbStocksService.deleteByPvbCodeAndComponent(pvbStocksDTOList));
    }

    @OperationCrmlog(description = "【PVB库存信息】-Excel导入",saveResultValue = false)
    @ApiOperation(value = "Excel导入,mode:insert(新增),covering(覆盖)")
    @PostMapping("/importExcel/{mode}")
    public Result<Boolean> importExcel(MultipartFile file, @PathVariable String mode) throws IOException {
        return Result.success(pvbStocksService.importExcel(file,mode));
    }

    @OperationCrmlog(description = "【PVB库存信息】-Excel导出",saveResultValue = false)
    @ApiOperation(value = "Excel导出")
    @GetMapping("/exportExcel")
    public Result<Boolean> exportExcel(HttpServletResponse response) throws Exception {
        pvbStocksService.exportExcel(response);
        return Result.success(true);
    }
    

}