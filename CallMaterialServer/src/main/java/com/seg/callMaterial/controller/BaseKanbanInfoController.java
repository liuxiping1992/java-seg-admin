package com.seg.callMaterial.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.aspect.OperationCrmlog;
import com.seg.callMaterial.model.dto.BaseKanbanInfoDTO;
import com.seg.callMaterial.model.dto.BaseKanbanInfoSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import com.seg.callMaterial.model.vo.BaseKanbanInfoVO;
import com.seg.callMaterial.service.BaseKanbanInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


/**
 * <p>
 * 看板基础信息 controller
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-01-25
 */
@Api(tags = "【看板基础信息】")
@RestController
@RequestMapping("/callMaterial/baseKanbanInfo")
public class BaseKanbanInfoController {
    @Resource
    private BaseKanbanInfoService baseKanbanInfoService;

    @OperationCrmlog(description = "【看板基础信息】-查询一个", saveResultValue = false)
    @ApiOperation(value = "查询一个")
    @GetMapping("/findOne")
    public Result<BaseKanbanInfoVO> findOne(BaseKanbanInfoSearchDTO baseKanbanInfoSearchDTO) {
        return Result.success(baseKanbanInfoService.findOne(baseKanbanInfoSearchDTO));
    }

    @OperationCrmlog(description = "【看板基础信息】-查询清单", saveResultValue = false)
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<BaseKanbanInfoVO>> findList(BaseKanbanInfoSearchDTO baseKanbanInfoSearchDTO) {
        return Result.success(baseKanbanInfoService.findList(baseKanbanInfoSearchDTO));
    }

    @OperationCrmlog(description = "【看板基础信息】-查询分页", saveResultValue = false)
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<BaseKanbanInfoVO>> findPage(IPageNumDTO iPageNumDTO, BaseKanbanInfoSearchDTO baseKanbanInfoSearchDTO) {
        return Result.success(baseKanbanInfoService.findPage(iPageNumDTO, baseKanbanInfoSearchDTO));
    }

    @OperationCrmlog(description = "【看板基础信息】-批量新增或者更新", saveResultValue = false)
    @ApiOperation(value = "批量新增或者更新")
    @PostMapping("/saveOrUpdateList")
    public Result<Boolean> saveOrUpdateList(@RequestBody List<BaseKanbanInfoDTO> baseKanbanInfoDTOList) {
        return Result.success(baseKanbanInfoService.saveOrUpdateList(baseKanbanInfoDTOList));
    }

    @OperationCrmlog(description = "【看板基础信息】-从SAP批量新增或者更新看板基础信息", saveResultValue = false)
    @ApiOperation(value = "从SAP批量新增或者更新看板基础信息")
    @GetMapping("/saveOrUpdateSapKanbanList")
    public Result<Boolean> saveOrUpdateSapKanbanList() {
        return Result.success(baseKanbanInfoService.saveOrUpdateSapKanbanList());
    }

    @OperationCrmlog(description = "【看板基础信息】-根据ids删除", saveResultValue = false)
    @ApiOperation(value = "根据ids，删除")
    @PostMapping("/deleteByID")
    public Result<Boolean> deleteByID(@RequestBody List<String> ids) {
        return Result.success(baseKanbanInfoService.deleteByID(ids));
    }

    @OperationCrmlog(description = "【看板基础信息】-Excle导入", saveResultValue = false)
    @ApiOperation(value = "Excle导入,mode:insert(新增),covering(覆盖)")
    @PostMapping("/importExcle/{mode}")
    public Result<Boolean> importExcle(MultipartFile file, @PathVariable String mode) throws IOException {
        return Result.success(baseKanbanInfoService.importExcle(file, mode));
    }

    @OperationCrmlog(description = "【看板基础信息】-Excle导出", saveResultValue = false)
    @ApiOperation(value = "Excle导出")
    @GetMapping("/exportExcle")
    public Result<Boolean> exportExcle(HttpServletResponse response) throws Exception {
        baseKanbanInfoService.exportExcle(response);
        return Result.success(true);
    }


}