package com.seg.callMaterial.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.aspect.OperationCrmlog;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.callMaterial.model.dto.ProductionMaterialNeedDTO;
import com.seg.callMaterial.model.dto.ProductionMaterialNeedSearchDTO;
import com.seg.model.response.Result;
import com.seg.callMaterial.model.vo.ProductionMaterialNeedVO;
import com.seg.callMaterial.service.ProductionMaterialNeedService;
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
 * controller
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-02-27
 */
@Api(tags = "【产品总成需求】")
@RestController
@RequestMapping("/callMaterial/productionMaterialNeed")
public class ProductionMaterialNeedController {
    @Resource
    private ProductionMaterialNeedService productionMaterialNeedService;

    @OperationCrmlog(description = "【产品总成需求】-查询一个", saveResultValue = false)
    @ApiOperation(value = "查询一个")
    @GetMapping("/findOne")
    public Result<ProductionMaterialNeedVO> findOne(ProductionMaterialNeedSearchDTO productionMaterialNeedSearchDTO) {
        return Result.success(productionMaterialNeedService.findOne(productionMaterialNeedSearchDTO));
    }

    @OperationCrmlog(description = "【产品总成需求】-查询清单", saveResultValue = false)
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<ProductionMaterialNeedVO>> findList(ProductionMaterialNeedSearchDTO productionMaterialNeedSearchDTO) {
        return Result.success(productionMaterialNeedService.findList(productionMaterialNeedSearchDTO));
    }

    @OperationCrmlog(description = "【产品总成需求】-查询分页", saveResultValue = false)
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<ProductionMaterialNeedVO>> findPage(IPageNumDTO iPageNumDTO, ProductionMaterialNeedSearchDTO productionMaterialNeedSearchDTO) {
        return Result.success(productionMaterialNeedService.findPage(iPageNumDTO, productionMaterialNeedSearchDTO));
    }

    @OperationCrmlog(description = "【产品总成需求】-批量新增或者更新", saveResultValue = false)
    @ApiOperation(value = "批量新增或者更新")
    @PostMapping("/saveOrUpdateList")
    public Result<Boolean> saveOrUpdateList(@RequestBody List<ProductionMaterialNeedDTO> productionMaterialNeedDTOList) {
        return Result.success(productionMaterialNeedService.saveOrUpdateList(productionMaterialNeedDTOList));
    }

    @OperationCrmlog(description = "【产品总成需求】-添加补偿总成需求", saveResultValue = false)
    @ApiOperation(value = "添加补偿总成需求")
    @PostMapping("/addTypeIsManual")
    public Result<Boolean> addTypeIsManual(@RequestBody ProductionMaterialNeedDTO productionMaterialNeedDTO) {
        return Result.success(productionMaterialNeedService.addTypeIsManual(productionMaterialNeedDTO));
    }

    @OperationCrmlog(description = "【产品总成需求】-根据ids删除", saveResultValue = false)
    @ApiOperation(value = "根据ids，删除")
    @PostMapping("/deleteByID")
    public Result<Boolean> deleteByID(@RequestBody List<String> ids) {
        return Result.success(productionMaterialNeedService.deleteByID(ids));
    }

    @OperationCrmlog(description = "【产品总成需求】-Excel导入", saveResultValue = false)
    @ApiOperation(value = "Excel导入,mode:insert(新增),covering(覆盖)")
    @PostMapping("/importExcel/{mode}")
    public Result<Boolean> importExcel(MultipartFile file, @PathVariable String mode) throws IOException {
        return Result.success(productionMaterialNeedService.importExcel(file, mode));
    }

    @OperationCrmlog(description = "【产品总成需求】-Excel导出", saveResultValue = false)
    @ApiOperation(value = "Excel导出")
    @GetMapping("/exportExcel")
    public Result<Boolean> exportExcel(HttpServletResponse response) throws Exception {
        productionMaterialNeedService.exportExcel(response);
        return Result.success(true);
    }
}