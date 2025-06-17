package com.seg.callMaterial.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.aspect.OperationCrmlog;
import com.seg.callMaterial.model.dto.AvailabilitySearchDTO;
import com.seg.callMaterial.model.dto.BomOutDataSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.callMaterial.model.dto.StartProductionDTO;
import com.seg.model.response.Result;
import com.seg.callMaterial.model.vo.*;
import com.seg.callMaterial.service.GeneralManageService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import javax.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 整理后的生产bom controller
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-24
 */
@Api(tags = "【一般的管理控制器】")
@RestController
@RequestMapping("/callMaterial/generalManage")
public class GeneralManageController {


    @Resource
    private GeneralManageService generalManageService;


    @OperationCrmlog(description = "【一般的管理控制器】-获得所有产线和总成的ValueLable",saveResultValue = false)
    @ApiOperation(value = "获得所有产线和总成的ValueLable")
    @GetMapping("/getLineCodeMaterialLableVO")
    public Result<List<ValueLablelVO>> getLineCodeMaterialLableVO() {
        return Result.success(generalManageService.getLineCodeMaterialLableVO());
    }

    @OperationCrmlog(description = "【一般的管理控制器】-从Redis获得所有产线和总成的ValueLable",saveResultValue = false)
    @ApiOperation(value = "从Redis获得所有产线和总成的ValueLable")
    @GetMapping("/getLineCodeMaterialLableVOByRedis")
    public Result<List<ValueLablelVO>> getLineCodeMaterialLableVOByRedis() {
        return Result.success(generalManageService.getLineCodeMaterialLableVOByRedis());
    }

    @OperationCrmlog(description = "【一般的管理控制器】-查询生产BOM叫料清单",saveResultValue = false)
    @ApiOperation(value = "查询生产BOM叫料清单")
    @GetMapping("/findProductionBOMCallMaterialList")
    public Result<List<ProductionBOMCallMaterialVO>> findProductionBOMCallMaterialList(BomOutDataSearchDTO bomOutDataSearchDTO) {
        return Result.success(generalManageService.findProductionBOMCallMaterialList(bomOutDataSearchDTO));
    }

    @OperationCrmlog(description = "【一般的管理控制器】-查询生产BOM叫料分页",saveResultValue = false)
    @ApiOperation(value = "查询生产BOM叫料分页")
    @GetMapping("/findProductionBOMCallMaterialPage")
    public Result<IPage<ProductionBOMCallMaterialVO>> findProductionBOMCallMaterialPage(IPageNumDTO iPageNumDTO, BomOutDataSearchDTO bomOutDataSearchDTO) {
        return Result.success(generalManageService.findProductionBOMCallMaterialPage(iPageNumDTO, bomOutDataSearchDTO));
    }

    @OperationCrmlog(description = "【一般的管理控制器】-查询静态物料有效性清单",saveResultValue = false)
    @ApiOperation(value = "查询静态物料有效性清单")
    @GetMapping("/findAvailabilityStaticMaterialList")
    public Result<List<AvailabilityStaticMaterial>> findAvailabilityStaticMaterialList(AvailabilitySearchDTO searchDTO) {
        return Result.success(generalManageService.findAvailabilityStaticMaterialList(searchDTO));
    }

    @OperationCrmlog(description = "【一般的管理控制器】-查询静态物料有效性分页",saveResultValue = false)
    @ApiOperation(value = "查询静态物料有效性分页")
    @GetMapping("/findAvailabilityStaticMaterialPage")
    public Result<IPage<AvailabilityStaticMaterial>> findAvailabilityStaticMaterialPage(IPageNumDTO iPageNumDTO, AvailabilitySearchDTO searchDTO) {
        return Result.success(generalManageService.findAvailabilityStaticMaterialPage(iPageNumDTO, searchDTO));
    }


    @OperationCrmlog(description = "【一般的管理控制器】-获得控制台数据", saveResultValue = false)
    @ApiOperation(value = "获得控制台数据")
    @GetMapping("/getControlBoardData/{lineCode}")
    public Result<ControlBoardVO> getControlBoardData(@PathVariable String lineCode)  {
        return Result.success(generalManageService.getControlBoardData(lineCode));
    }


    @ApiOperation(value = "大屏展示驾驶舱")
    @GetMapping("/getCallMaterAnalysis")
    public Result<CallMaterAnalysisVO> getCallMaterAnalysis()  {
        return Result.success(generalManageService.getCallMaterAnalysis());
    }

    @OperationCrmlog(description = "【一般的管理控制器】-停止生产流程", saveResultValue = false)
    @ApiOperation(value = "停止生产流程")
    @PostMapping("/stopProduction")
    public Result<Boolean> stopProduction(@RequestBody StartProductionDTO startProductionDTO) {
        String lineCode = startProductionDTO.getLineCode();
        return Result.success(generalManageService.stopProduction(lineCode));
    }

    @OperationCrmlog(description = "【一般的管理控制器】-开始换型生产", saveResultValue = false)
    @ApiOperation(value = "开始换型生产")
    @PostMapping("/changeProduction")
    public Result<Boolean> changeProduction(@RequestBody StartProductionDTO startProductionDTO) {
        return Result.success(generalManageService.changeProduction(startProductionDTO));
    }


    @OperationCrmlog(description = "【一般的管理控制器】-计算在生产中的产线的产量", saveResultValue = false)
    @ApiOperation(value = "计算在生产中的产线的产量")
    @GetMapping("/calculateActiveLineCodeQuantity")
    public Result<Boolean> calculateActiveLineCodeQuantity()  {
        return Result.success(generalManageService.calculateActiveLineCodeQuantity());
    }


    @OperationCrmlog(description = "【一般的管理控制器】-计算在指定产线的产量", saveResultValue = false)
    @ApiOperation(value = "计算在指定产线的产量")
    @GetMapping("/calculateLineCodeQuantity/{lineCode}")
    public Result<Boolean> calculateLineCodeQuantity(@PathVariable String lineCode)  {
        return Result.success(generalManageService.calculateLineCodeQuantity(lineCode));
    }

}
