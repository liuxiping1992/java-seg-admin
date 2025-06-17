package com.seg.callMaterial.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.aspect.OperationCrmlog;
import com.seg.callMaterial.model.dto.CallKanbanLogDTO;
import com.seg.callMaterial.model.dto.CallKanbanLogSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import com.seg.callMaterial.model.vo.CallKanbanLogVO;
import com.seg.callMaterial.service.CallKanbanLogService;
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
 * 看板叫料日志 controller
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-03-19
 */
@Api(tags = "【看板叫料日志】")
@RestController
@RequestMapping("/callMaterial/callKanbanLog")
public class CallKanbanLogController {
    @Resource
    private CallKanbanLogService callKanbanLogService;

    @OperationCrmlog(description = "【看板叫料日志】-查询一个", saveResultValue = false)
    @ApiOperation(value = "查询一个")
    @GetMapping("/findOne")
    public Result<CallKanbanLogVO> findOne(CallKanbanLogSearchDTO callKanbanLogSearchDTO) {
        return Result.success(callKanbanLogService.findOne(callKanbanLogSearchDTO));
    }

    @OperationCrmlog(description = "【看板叫料日志】-查询清单", saveResultValue = false)
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<CallKanbanLogVO>> findList(CallKanbanLogSearchDTO callKanbanLogSearchDTO) {
        return Result.success(callKanbanLogService.findList(callKanbanLogSearchDTO));
    }

    @OperationCrmlog(description = "【看板叫料日志】-查询分页", saveResultValue = false)
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<CallKanbanLogVO>> findPage(IPageNumDTO iPageNumDTO, CallKanbanLogSearchDTO callKanbanLogSearchDTO) {
        return Result.success(callKanbanLogService.findPage(iPageNumDTO, callKanbanLogSearchDTO));
    }

    @OperationCrmlog(description = "【看板叫料日志】-批量新增或者更新", saveResultValue = false)
    @ApiOperation(value = "批量新增或者更新")
    @PostMapping("/saveOrUpdateList")
    public Result<Boolean> saveOrUpdateList(@RequestBody List<CallKanbanLogDTO> callKanbanLogDTOList) {
        return Result.success(callKanbanLogService.saveOrUpdateList(callKanbanLogDTOList));
    }

    @OperationCrmlog(description = "【看板叫料日志】-根据ids删除", saveResultValue = false)
    @ApiOperation(value = "根据ids，删除")
    @PostMapping("/deleteByID")
    public Result<Boolean> deleteByID(@RequestBody List<String> ids) {
        return Result.success(callKanbanLogService.deleteByID(ids));
    }

    @OperationCrmlog(description = "【看板叫料日志】-Excel导入", saveResultValue = false)
    @ApiOperation(value = "Excel导入,mode:insert(新增),covering(覆盖)")
    @PostMapping("/importExcel/{mode}")
    public Result<Boolean> importExcel(MultipartFile file, @PathVariable String mode) throws IOException {
        return Result.success(callKanbanLogService.importExcel(file, mode));
    }

    @OperationCrmlog(description = "【看板叫料日志】-Excel导出", saveResultValue = false)
    @ApiOperation(value = "Excel导出")
    @GetMapping("/exportExcel")
    public Result<Boolean> exportExcel(HttpServletResponse response) throws Exception {
        callKanbanLogService.exportExcel(response);
        return Result.success(true);
    }


}