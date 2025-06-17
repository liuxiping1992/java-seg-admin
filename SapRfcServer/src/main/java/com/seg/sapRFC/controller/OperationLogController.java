package com.seg.sapRFC.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.sapRFC.model.dto.OperationLogDTO;
import com.seg.sapRFC.model.dto.OperationLogSearchDTO;
import com.seg.model.response.Result;
import com.seg.sapRFC.model.vo.OperationLogVO;
import com.seg.sapRFC.service.OperationLogService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;


/**
 * <p>
 * 操作日志 controller
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-23
 */
@Api(tags = "【操作日志】")
@RestController
@RequestMapping("/sapInterface/operationLog")
public class OperationLogController {
    @Resource
    private OperationLogService operationLogService;


    @ApiOperation(value = "查询一个")
    @GetMapping("/findOne")
    public Result<OperationLogVO> findOne(OperationLogSearchDTO operationLogSearchDTO) {
        return Result.success(operationLogService.findOne(operationLogSearchDTO));
    }

    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<OperationLogVO>> findList(OperationLogSearchDTO operationLogSearchDTO) {
        return Result.success(operationLogService.findList(operationLogSearchDTO));
    }

    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<OperationLogVO>> findPage(IPageNumDTO iPageNumDTO, OperationLogSearchDTO operationLogSearchDTO) {
        return Result.success(operationLogService.findPage(iPageNumDTO, operationLogSearchDTO));
    }

    @ApiOperation(value = "批量新增或者更新")
    @PostMapping("/saveOrUpdateList")
    public Result<Boolean> saveOrUpdateList(@RequestBody List<OperationLogDTO> operationLogDTOList) {
        return Result.success(operationLogService.saveOrUpdateList(operationLogDTOList));
    }

    @ApiOperation(value = "根据ids，删除")
    @PostMapping("/deleteByID")
    public Result<Boolean> deleteByID(@RequestBody List<String> ids) {
        return Result.success(operationLogService.deleteByID(ids));
    }









}