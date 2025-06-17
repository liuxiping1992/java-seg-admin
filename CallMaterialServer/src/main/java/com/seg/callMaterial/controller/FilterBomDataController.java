package com.seg.callMaterial.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.aspect.OperationCrmlog;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import javax.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import com.seg.callMaterial.service.FilterBomDataService;
import com.seg.callMaterial.model.vo.FilterBomDataVO;
import com.seg.callMaterial.model.dto.FilterBomDataDTO;
import com.seg.callMaterial.model.dto.FilterBomDataSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


/**
 * <p>
 * 过滤掉的物料 controller
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-24
 */
@Api(tags = "【过滤掉的物料】")
@RestController
@RequestMapping("/callMaterial/filterBomData")
public class FilterBomDataController {
    @Resource
    private FilterBomDataService filterBomDataService;

    @OperationCrmlog(description = "【过滤掉的物料】-查询一个", saveResultValue = false)
    @ApiOperation(value = "查询一个")
    @GetMapping("/findOne")
    public Result<FilterBomDataVO> findOne(FilterBomDataSearchDTO filterBomDataSearchDTO) {
        return Result.success(filterBomDataService.findOne(filterBomDataSearchDTO));
    }

    @OperationCrmlog(description = "【过滤掉的物料】-查询清单", saveResultValue = false)
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<FilterBomDataVO>> findList(FilterBomDataSearchDTO filterBomDataSearchDTO) {
        return Result.success(filterBomDataService.findList(filterBomDataSearchDTO));
    }

    @OperationCrmlog(description = "【过滤掉的物料】-查询分页", saveResultValue = false)
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<FilterBomDataVO>> findPage(IPageNumDTO iPageNumDTO, FilterBomDataSearchDTO filterBomDataSearchDTO) {
        return Result.success(filterBomDataService.findPage(iPageNumDTO, filterBomDataSearchDTO));
    }

    @OperationCrmlog(description = "【过滤掉的物料】-批量新增或者更新", saveResultValue = false)
    @ApiOperation(value = "批量新增或者更新")
    @PostMapping("/saveOrUpdateList")
    public Result<Boolean> saveOrUpdateList(@RequestBody List<FilterBomDataDTO> filterBomDataDTOList) {
        return Result.success(filterBomDataService.saveOrUpdateList(filterBomDataDTOList));
    }

    @OperationCrmlog(description = "【过滤掉的物料】-根据ids删除", saveResultValue = false)
    @ApiOperation(value = "根据ids，删除")
    @PostMapping("/deleteByID")
    public Result<Boolean> deleteByID(@RequestBody List<String> ids) {
        return Result.success(filterBomDataService.deleteByID(ids));
    }

    @OperationCrmlog(description = "【过滤掉的物料】-Excel导入", saveResultValue = false)
    @ApiOperation(value = "Excel导入,mode:insert(新增),covering(覆盖)")
    @PostMapping("/importExcel/{mode}")
    public Result<Boolean> importExcel(MultipartFile file, @PathVariable String mode) throws IOException {
        return Result.success(filterBomDataService.importExcel(file, mode));
    }

    @OperationCrmlog(description = "【过滤掉的物料】-Excel导出", saveResultValue = false)
    @ApiOperation(value = "Excel导出")
    @GetMapping("/exportExcel")
    public Result<Boolean> exportExcel(HttpServletResponse response) throws Exception {
        filterBomDataService.exportExcel(response);
        return Result.success(true);
    }


}