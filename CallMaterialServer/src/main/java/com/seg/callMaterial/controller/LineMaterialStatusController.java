package com.seg.callMaterial.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.aspect.OperationCrmlog;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import javax.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import com.seg.callMaterial.service.LineMaterialStatusService;
import com.seg.callMaterial.model.vo.LineMaterialStatusVO;
import com.seg.callMaterial.model.dto.LineMaterialStatusDTO;
import com.seg.callMaterial.model.dto.LineMaterialStatusSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


/**
 * <p>
 * 产线总成生产状态 controller
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-03-07
 */
@Api(tags = "【产线总成生产状态】")
@RestController
@RequestMapping("/callMaterial/lineMaterialStatus")
public class LineMaterialStatusController {
    @Resource
    private LineMaterialStatusService lineMaterialStatusService;

    @OperationCrmlog(description = "【产线总成生产状态】-查询一个", saveResultValue = false)
    @ApiOperation(value = "查询一个")
    @GetMapping("/findOne")
    public Result<LineMaterialStatusVO> findOne(LineMaterialStatusSearchDTO lineMaterialStatusSearchDTO) {
        return Result.success(lineMaterialStatusService.findOne(lineMaterialStatusSearchDTO));
    }

    @OperationCrmlog(description = "【产线总成生产状态】-查询清单", saveResultValue = false)
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<LineMaterialStatusVO>> findList(LineMaterialStatusSearchDTO lineMaterialStatusSearchDTO) {
        return Result.success(lineMaterialStatusService.findList(lineMaterialStatusSearchDTO));
    }

    @OperationCrmlog(description = "【产线总成生产状态】-查询分页", saveResultValue = false)
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<LineMaterialStatusVO>> findPage(IPageNumDTO iPageNumDTO, LineMaterialStatusSearchDTO lineMaterialStatusSearchDTO) {
        return Result.success(lineMaterialStatusService.findPage(iPageNumDTO, lineMaterialStatusSearchDTO));
    }

    @OperationCrmlog(description = "【产线总成生产状态】-批量新增或者更新", saveResultValue = false)
    @ApiOperation(value = "批量新增或者更新")
    @PostMapping("/saveOrUpdateList")
    public Result<Boolean> saveOrUpdateList(@RequestBody List<LineMaterialStatusDTO> lineMaterialStatusDTOList) {
        return Result.success(lineMaterialStatusService.saveOrUpdateList(lineMaterialStatusDTOList));
    }

    @OperationCrmlog(description = "【产线总成生产状态】-根据ids删除", saveResultValue = false)
    @ApiOperation(value = "根据ids，删除")
    @PostMapping("/deleteByID")
    public Result<Boolean> deleteByID(@RequestBody List<String> ids) {
        return Result.success(lineMaterialStatusService.deleteByID(ids));
    }

    @OperationCrmlog(description = "【产线总成生产状态】-Excel导入", saveResultValue = false)
    @ApiOperation(value = "Excel导入,mode:insert(新增),covering(覆盖)")
    @PostMapping("/importExcel/{mode}")
    public Result<Boolean> importExcel(MultipartFile file, @PathVariable String mode) throws IOException {
        return Result.success(lineMaterialStatusService.importExcel(file, mode));
    }

    @OperationCrmlog(description = "【产线总成生产状态】-Excel导出", saveResultValue = false)
    @ApiOperation(value = "Excel导出")
    @GetMapping("/exportExcel")
    public Result<Boolean> exportExcel(HttpServletResponse response) throws Exception {
        lineMaterialStatusService.exportExcel(response);
        return Result.success(true);
    }


}