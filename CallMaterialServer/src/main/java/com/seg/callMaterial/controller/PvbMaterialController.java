package com.seg.callMaterial.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.aspect.OperationCrmlog;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import javax.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import com.seg.callMaterial.service.PvbMaterialService;
import com.seg.callMaterial.model.vo.PvbMaterialVO;
import com.seg.callMaterial.model.dto.PvbMaterialDTO;
import com.seg.callMaterial.model.dto.PvbMaterialSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


/**
 * <p>
 * PVB中的总成号 controller
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-03-22
 */
@Api(tags = "【PVB中的总成号】")
@RestController
@RequestMapping("/callMaterial/pvbMaterial")
public class PvbMaterialController {
    @Resource
    private PvbMaterialService pvbMaterialService;

    @OperationCrmlog(description = "【PVB中的总成号】-查询一个", saveResultValue = false)
    @ApiOperation(value = "查询一个")
    @GetMapping("/findOne")
    public Result<PvbMaterialVO> findOne(PvbMaterialSearchDTO pvbMaterialSearchDTO) {
        return Result.success(pvbMaterialService.findOne(pvbMaterialSearchDTO));
    }

    @OperationCrmlog(description = "【PVB中的总成号】-查询清单", saveResultValue = false)
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<PvbMaterialVO>> findList(PvbMaterialSearchDTO pvbMaterialSearchDTO) {
        return Result.success(pvbMaterialService.findList(pvbMaterialSearchDTO));
    }

    @OperationCrmlog(description = "【PVB中的总成号】-查询分页", saveResultValue = false)
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<PvbMaterialVO>> findPage(IPageNumDTO iPageNumDTO, PvbMaterialSearchDTO pvbMaterialSearchDTO) {
        return Result.success(pvbMaterialService.findPage(iPageNumDTO, pvbMaterialSearchDTO));
    }

    @OperationCrmlog(description = "【PVB中的总成号】-批量新增或者更新", saveResultValue = false)
    @ApiOperation(value = "批量新增或者更新")
    @PostMapping("/saveOrUpdateList")
    public Result<Boolean> saveOrUpdateList(@RequestBody List<PvbMaterialDTO> pvbMaterialDTOList) {
        return Result.success(pvbMaterialService.saveOrUpdateList(pvbMaterialDTOList));
    }

    @OperationCrmlog(description = "【PVB中的总成号】-根据ids删除", saveResultValue = false)
    @ApiOperation(value = "根据ids，删除")
    @PostMapping("/deleteByID")
    public Result<Boolean> deleteByID(@RequestBody List<String> ids) {
        return Result.success(pvbMaterialService.deleteByID(ids));
    }

    @OperationCrmlog(description = "【PVB中的总成号】-Excel导入", saveResultValue = false)
    @ApiOperation(value = "Excel导入,mode:insert(新增),covering(覆盖)")
    @PostMapping("/importExcel/{mode}")
    public Result<Boolean> importExcel(MultipartFile file, @PathVariable String mode) throws IOException {
        return Result.success(pvbMaterialService.importExcel(file, mode));
    }

    @OperationCrmlog(description = "【PVB中的总成号】-Excel导出", saveResultValue = false)
    @ApiOperation(value = "Excel导出")
    @GetMapping("/exportExcel")
    public Result<Boolean> exportExcel(HttpServletResponse response) throws Exception {
        pvbMaterialService.exportExcel(response);
        return Result.success(true);
    }

    @OperationCrmlog(description = "【整理后的生产bom】-Excel导入BOM", saveResultValue = false)
    @ApiOperation(value = "Excel导入BOM")
    @PostMapping("/importBOM/{id}")
    public Result<Boolean> importBOM(MultipartFile file, @PathVariable String id) throws IOException {
        return Result.success(pvbMaterialService.importBOM(file, id));
    }


    @ApiOperation(value = "通过BOM_TRANSFER获得Excel")
    @GetMapping("/exportExcelByBOMTRANSFER_v1")
    public void exportExcelByBOMTRANSFER_v1(@RequestParam("plant") String plant, @RequestParam("material") String material,
                                     HttpServletResponse response) throws Exception {
        pvbMaterialService.exportExcelByBOMTRANSFER_v1(plant, material, response);
    }


    @ApiOperation(value = "通过CS12的BAPI获得Excel")
    @GetMapping("/exportExcelByCS12_v1")
    public void exportExcelByCS12_v1(@RequestParam("plant") String plant, @RequestParam("material") String material,
                                     HttpServletResponse response) throws Exception {
        pvbMaterialService.exportExcelByCS12_v1(plant, material, response);
    }


    @ApiOperation(value = "通过CS12的BAPI获得Excel")
    @GetMapping("/exportExcelByCS12_v2")
    public void exportExcelByCS12_v2(@RequestParam("plant") String plant, @RequestParam("material") String material,
                                     HttpServletResponse response) throws Exception {
        pvbMaterialService.exportExcelByCS12_v2(plant, material, response);
    }
}