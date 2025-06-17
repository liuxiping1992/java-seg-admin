package com.seg.callMaterial.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.aspect.OperationCrmlog;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.callMaterial.model.dto.LineMaterialRecordDTO;
import com.seg.callMaterial.model.dto.LineMaterialRecordSearchDTO;
import com.seg.model.response.Result;
import com.seg.callMaterial.model.vo.LineMaterialRecordVO;
import com.seg.callMaterial.service.LineMaterialRecordService;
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
 * @since 2024-02-28
 */
@Api(tags = "【产线总成换型记录】")
@RestController
@RequestMapping("/callMaterial/lineMaterialRecord")
public class LineMaterialRecordController {
    @Resource
    private LineMaterialRecordService lineMaterialRecordService;

    @OperationCrmlog(description = "【产线总成换型记录】-查询一个", saveResultValue = false)
    @ApiOperation(value = "查询一个")
    @GetMapping("/findOne")
    public Result<LineMaterialRecordVO> findOne(LineMaterialRecordSearchDTO lineMaterialRecordSearchDTO) {
        return Result.success(lineMaterialRecordService.findOne(lineMaterialRecordSearchDTO));
    }

    @OperationCrmlog(description = "【产线总成换型记录】-查询清单", saveResultValue = false)
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<LineMaterialRecordVO>> findList(LineMaterialRecordSearchDTO lineMaterialRecordSearchDTO) {
        return Result.success(lineMaterialRecordService.findList(lineMaterialRecordSearchDTO));
    }

    @OperationCrmlog(description = "【产线总成换型记录】-查询分页", saveResultValue = false)
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<LineMaterialRecordVO>> findPage(IPageNumDTO iPageNumDTO, LineMaterialRecordSearchDTO lineMaterialRecordSearchDTO) {
        return Result.success(lineMaterialRecordService.findPage(iPageNumDTO, lineMaterialRecordSearchDTO));
    }

    @OperationCrmlog(description = "【产线总成换型记录】-批量新增或者更新", saveResultValue = false)
    @ApiOperation(value = "批量新增或者更新")
    @PostMapping("/saveOrUpdateList")
    public Result<Boolean> saveOrUpdateList(@RequestBody List<LineMaterialRecordDTO> lineMaterialRecordDTOList) {
        return Result.success(lineMaterialRecordService.saveOrUpdateList(lineMaterialRecordDTOList));
    }

    @OperationCrmlog(description = "【产线总成换型记录】-根据ids删除", saveResultValue = false)
    @ApiOperation(value = "根据ids，删除")
    @PostMapping("/deleteByID")
    public Result<Boolean> deleteByID(@RequestBody List<String> ids) {
        return Result.success(lineMaterialRecordService.deleteByID(ids));
    }

    @OperationCrmlog(description = "【产线总成换型记录】-Excel导入", saveResultValue = false)
    @ApiOperation(value = "Excel导入,mode:insert(新增),covering(覆盖)")
    @PostMapping("/importExcel/{mode}")
    public Result<Boolean> importExcel(MultipartFile file, @PathVariable String mode) throws IOException {
        return Result.success(lineMaterialRecordService.importExcel(file, mode));
    }

    @OperationCrmlog(description = "【产线总成换型记录】-Excel导出", saveResultValue = false)
    @ApiOperation(value = "Excel导出")
    @GetMapping("/exportExcel")
    public Result<Boolean> exportExcel(HttpServletResponse response) throws Exception {
        lineMaterialRecordService.exportExcel(response);
        return Result.success(true);
    }


}