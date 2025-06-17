package com.seg.callMaterial.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.aspect.OperationCrmlog;
import com.seg.callMaterial.model.dto.CallKanbanDTO;
import com.seg.callMaterial.model.dto.CallKanbanSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import com.seg.callMaterial.model.vo.CallKanbanVO;
import com.seg.callMaterial.service.CallKanbanService;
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
 * 看板叫料 controller
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-03-19
 */
@Api(tags = "【看板叫料】")
@RestController
@RequestMapping("/callMaterial/callKanban")
public class CallKanbanController {
    @Resource
    private CallKanbanService callKanbanService;

    @OperationCrmlog(description = "【看板叫料】-查询一个", saveResultValue = false)
    @ApiOperation(value = "查询一个")
    @GetMapping("/findOne")
    public Result<CallKanbanVO> findOne(CallKanbanSearchDTO callKanbanSearchDTO) {
        return Result.success(callKanbanService.findOne(callKanbanSearchDTO));
    }

    @OperationCrmlog(description = "【看板叫料】-查询清单", saveResultValue = false)
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<CallKanbanVO>> findList(CallKanbanSearchDTO callKanbanSearchDTO) {
        return Result.success(callKanbanService.findList(callKanbanSearchDTO));
    }

    @OperationCrmlog(description = "【看板叫料】-查询分页", saveResultValue = false)
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<CallKanbanVO>> findPage(IPageNumDTO iPageNumDTO, CallKanbanSearchDTO callKanbanSearchDTO) {
        return Result.success(callKanbanService.findPage(iPageNumDTO, callKanbanSearchDTO));
    }

    @OperationCrmlog(description = "【看板叫料】-状态切换至等待叫料", saveResultValue = false)
    @ApiOperation(value = "状态切换至等待叫料")
    @PostMapping("/changeStateTOWait")
    public Result<Boolean> changeStateTOWait(@RequestBody List<String> ids) {
        return Result.success(callKanbanService.changeStateTOWait(ids));
    }

    @OperationCrmlog(description = "【看板叫料】-状态切换至取消叫料", saveResultValue = false)
    @ApiOperation(value = "状态切换至取消叫料")
    @PostMapping("/changeStateTOCancel")
    public Result<Boolean> changeStateTOCancel(@RequestBody List<String> ids) {
        return Result.success(callKanbanService.changeStateTOCancel(ids));
    }

    @OperationCrmlog(description = "【看板叫料】-添加补偿看板需求", saveResultValue = false)
    @ApiOperation(value = "添加补偿看板需求")
    @PostMapping("/addTypeIsManual")
    public Result<Boolean> addTypeIsManual(@RequestBody CallKanbanDTO callKanbanDTO) {
        return Result.success(callKanbanService.addTypeIsManual(callKanbanDTO));
    }

    @OperationCrmlog(description = "【看板叫料】-批量新增或者更新", saveResultValue = false)
    @ApiOperation(value = "批量新增或者更新")
    @PostMapping("/saveOrUpdateList")
    public Result<Boolean> saveOrUpdateList(@RequestBody List<CallKanbanDTO> callKanbanDTOList) {
        return Result.success(callKanbanService.saveOrUpdateList(callKanbanDTOList));
    }

    @OperationCrmlog(description = "【看板叫料】-根据ids删除", saveResultValue = false)
    @ApiOperation(value = "根据ids，删除")
    @PostMapping("/deleteByID")
    public Result<Boolean> deleteByID(@RequestBody List<String> ids) {
        return Result.success(callKanbanService.deleteByID(ids));
    }

    @OperationCrmlog(description = "【看板叫料】-运行SAP看板叫料ByIds", saveResultValue = false)
    @ApiOperation(value = "运行SAP看板叫料ByIds")
    @PostMapping("/runSAPCallKanBanByIds")
    public Result<Boolean> runSAPCallKanBanByIds(@RequestBody List<String> ids) {
        return Result.success(callKanbanService.runSAPCallKanBanByIds(ids));
    }

    @OperationCrmlog(description = "【看板叫料】-运行SAP看板叫料时间最早的一个", saveResultValue = false)
    @ApiOperation(value = "运行SAP看板叫料时间最早的一个")
    @PostMapping("/runSAPCallKanBanTop1")
    public Result<Boolean> runSAPCallKanBanTop1() {
        return Result.success(callKanbanService.runSAPCallKanBanTop1());
    }

    @OperationCrmlog(description = "【看板叫料】-Excel导入", saveResultValue = false)
    @ApiOperation(value = "Excel导入,mode:insert(新增),covering(覆盖)")
    @PostMapping("/importExcel/{mode}")
    public Result<Boolean> importExcel(MultipartFile file, @PathVariable String mode) throws IOException {
        return Result.success(callKanbanService.importExcel(file, mode));
    }

    @OperationCrmlog(description = "【看板叫料】-Excel导出", saveResultValue = false)
    @ApiOperation(value = "Excel导出")
    @GetMapping("/exportExcel")
    public Result<Boolean> exportExcel(HttpServletResponse response) throws Exception {
        callKanbanService.exportExcel(response);
        return Result.success(true);
    }

    @OperationCrmlog(description = "【看板叫料】-运行SAP看板叫料", saveResultValue = false)
    @ApiOperation(value = "运行SAP看板叫料")
    @GetMapping("/runSAPCallKanBan")
    public Result<Boolean> runSAPCallKanBan(@RequestParam("max") int max){
        return Result.success(callKanbanService.runSAPCallKanBan(max));
    }


}