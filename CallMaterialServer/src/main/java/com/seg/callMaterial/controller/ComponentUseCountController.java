package com.seg.callMaterial.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.aspect.OperationCrmlog;
import com.seg.callMaterial.model.dto.ComponentUseCountDTO;
import com.seg.callMaterial.model.dto.ComponentUseCountSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import com.seg.callMaterial.model.vo.ComponentUseCountVO;
import com.seg.callMaterial.service.ComponentUseCountService;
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
@Api(tags = "【原材料消耗计数】")
@RestController
@RequestMapping("/callMaterial/componentUseCount")
public class ComponentUseCountController {
    @Resource
    private ComponentUseCountService componentUseCountService;

    @OperationCrmlog(description = "【原材料消耗计数】-查询一个", saveResultValue = false)
    @ApiOperation(value = "查询一个")
    @GetMapping("/findOne")
    public Result<ComponentUseCountVO> findOne(ComponentUseCountSearchDTO componentUseCountSearchDTO) {
        return Result.success(componentUseCountService.findOne(componentUseCountSearchDTO));
    }

    @OperationCrmlog(description = "【原材料消耗计数】-查询清单", saveResultValue = false)
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<ComponentUseCountVO>> findList(ComponentUseCountSearchDTO componentUseCountSearchDTO) {
        return Result.success(componentUseCountService.findList(componentUseCountSearchDTO));
    }

    @OperationCrmlog(description = "【原材料消耗计数】-查询分页", saveResultValue = false)
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<ComponentUseCountVO>> findPage(IPageNumDTO iPageNumDTO, ComponentUseCountSearchDTO componentUseCountSearchDTO) {
        return Result.success(componentUseCountService.findPage(iPageNumDTO, componentUseCountSearchDTO));
    }

    @OperationCrmlog(description = "【原材料消耗计数】-批量新增或者更新", saveResultValue = false)
    @ApiOperation(value = "批量新增或者更新")
    @PostMapping("/saveOrUpdateList")
    public Result<Boolean> saveOrUpdateList(@RequestBody List<ComponentUseCountDTO> componentUseCountDTOList) {
        return Result.success(componentUseCountService.saveOrUpdateList(componentUseCountDTOList));
    }

    @OperationCrmlog(description = "【原材料消耗计数】-根据ids删除", saveResultValue = false)
    @ApiOperation(value = "根据ids，删除")
    @PostMapping("/deleteByID")
    public Result<Boolean> deleteByID(@RequestBody List<String> ids) {
        return Result.success(componentUseCountService.deleteByID(ids));
    }

    @OperationCrmlog(description = "【原材料消耗计数】-Excel导入", saveResultValue = false)
    @ApiOperation(value = "Excel导入,mode:insert(新增),covering(覆盖)")
    @PostMapping("/importExcel/{mode}")
    public Result<Boolean> importExcel(MultipartFile file, @PathVariable String mode) throws IOException {
        return Result.success(componentUseCountService.importExcel(file, mode));
    }

    @OperationCrmlog(description = "【原材料消耗计数】-Excel导出", saveResultValue = false)
    @ApiOperation(value = "Excel导出")
    @GetMapping("/exportExcel")
    public Result<Boolean> exportExcel(HttpServletResponse response) throws Exception {
        componentUseCountService.exportExcel(response);
        return Result.success(true);
    }

    @OperationCrmlog(description = "【原材料消耗计数】-计算原材料消耗计数", saveResultValue = false)
    @ApiOperation(value = "计算原材料消耗计数")
    @GetMapping("/calculateComponentUsage")
    public Result<Boolean> calculateComponentUsage() {
        return Result.success(componentUseCountService.calculateComponentUsage());
    }

    @OperationCrmlog(description = "【原材料消耗计数】-批量更新看板剩余数量", saveResultValue = false)
    @ApiOperation(value = "批量更新看板剩余数量")
    @PostMapping("/updateRemainCountList")
    public Result<Boolean> updateRemainCountList(@RequestBody List<ComponentUseCountDTO> componentUseCountDTOList) {
        return Result.success(componentUseCountService.updateRemainCountList(componentUseCountDTOList));
    }

    @OperationCrmlog(description = "【原材料消耗计数】-从SAP批量更新看板剩余数量", saveResultValue = false)
    @ApiOperation(value = "从SAP批量更新看板剩余数量")
    @GetMapping("/updateSapRemainCountList")
    public Result<List<ComponentUseCountVO>> updateSapRemainCountList(ComponentUseCountSearchDTO searchDTO) {
        String lineCode = searchDTO.getLineCode();
        String component = searchDTO.getComponent();
        return Result.success(componentUseCountService.updateSapRemainCountList(lineCode, component));
    }

}