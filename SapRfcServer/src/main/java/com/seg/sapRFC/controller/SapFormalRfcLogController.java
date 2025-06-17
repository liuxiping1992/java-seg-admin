package com.seg.sapRFC.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.sapRFC.aspect.OperationCrmlog;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.sapRFC.model.dto.SapRfcLogDTO;
import com.seg.sapRFC.model.dto.SapRfcLogSearchDTO;
import com.seg.model.response.Result;
import com.seg.sapRFC.model.vo.SapRfcLogVO;
import com.seg.sapRFC.serviceFormal.SapFormalRfcLogService;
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
 * @since 2024-05-08
 */
@Api(tags = "【正式RFC操作日志】")
@RestController
@RequestMapping("/sapInterface/sapFormalRfcLog")
public class SapFormalRfcLogController {
    @Resource
    private SapFormalRfcLogService sapFormalRfcLogService;

    @OperationCrmlog(description = "【正式RFC操作日志】-查询一个")
    @ApiOperation(value = "查询一个")
    @GetMapping("/findOne")
    public Result<SapRfcLogVO> findOne(SapRfcLogSearchDTO sapRfcLogSearchDTO) {
        return Result.success(sapFormalRfcLogService.findOne(sapRfcLogSearchDTO));
    }

    @OperationCrmlog(description = "【正式RFC操作日志】-查询清单")
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<SapRfcLogVO>> findList(SapRfcLogSearchDTO sapRfcLogSearchDTO) {
        return Result.success(sapFormalRfcLogService.findList(sapRfcLogSearchDTO));
    }

    @OperationCrmlog(description = "【正式RFC操作日志】-查询分页")
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<SapRfcLogVO>> findPage(IPageNumDTO iPageNumDTO, SapRfcLogSearchDTO sapRfcLogSearchDTO) {
        return Result.success(sapFormalRfcLogService.findPage(iPageNumDTO, sapRfcLogSearchDTO));
    }

    @OperationCrmlog(description = "【正式RFC操作日志】-批量新增或者更新")
    @ApiOperation(value = "批量新增或者更新")
    @PostMapping("/saveOrUpdateList")
    public Result<Boolean> saveOrUpdateList(@RequestBody List<SapRfcLogDTO> sapRfcLogDTOList) {
        return Result.success(sapFormalRfcLogService.saveOrUpdateList(sapRfcLogDTOList));
    }

    @OperationCrmlog(description = "【正式RFC操作日志】-根据ids删除")
    @ApiOperation(value = "根据ids，删除")
    @PostMapping("/deleteByID")
    public Result<Boolean> deleteByID(@RequestBody List<String> ids) {
        return Result.success(sapFormalRfcLogService.deleteByID(ids));
    }

}