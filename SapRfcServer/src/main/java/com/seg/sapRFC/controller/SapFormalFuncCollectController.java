package com.seg.sapRFC.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.sapRFC.aspect.OperationCrmlog;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.sapRFC.model.dto.SapFuncCollectDTO;
import com.seg.sapRFC.model.dto.SapFuncCollectSearchDTO;
import com.seg.model.response.Result;
import com.seg.sapRFC.model.vo.SapFuncCollectVO;
import com.seg.sapRFC.serviceFormal.SapFormalFuncCollectService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;


/**
 * <p>
 *  controller
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-09
 */
@Api(tags = "【正式SAP方法收藏】")
@RestController
@RequestMapping("/sapInterface/sapFormalFuncCollect")
public class SapFormalFuncCollectController {
    @Resource
    private SapFormalFuncCollectService sapFormalFuncCollectService;

    @OperationCrmlog(description = "【正式SAP方法收藏】-查询一个")
    @ApiOperation(value = "查询一个")
    @GetMapping("/findOne")
    public Result<SapFuncCollectVO> findOne(SapFuncCollectSearchDTO sapFuncCollectSearchDTO) {
        return Result.success(sapFormalFuncCollectService.findOne(sapFuncCollectSearchDTO));
    }

    @OperationCrmlog(description = "【正式SAP方法收藏】-查询清单")
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<SapFuncCollectVO>> findList(SapFuncCollectSearchDTO sapFuncCollectSearchDTO) {
        return Result.success(sapFormalFuncCollectService.findList(sapFuncCollectSearchDTO));
    }

    @OperationCrmlog(description = "【正式SAP方法收藏】-查询分页")
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<SapFuncCollectVO>> findPage(IPageNumDTO iPageNumDTO, SapFuncCollectSearchDTO sapFuncCollectSearchDTO) {
        return Result.success(sapFormalFuncCollectService.findPage(iPageNumDTO, sapFuncCollectSearchDTO));
    }

    @OperationCrmlog(description = "【正式SAP方法收藏】-批量新增或者更新")
    @ApiOperation(value = "批量新增或者更新")
    @PostMapping("/saveOrUpdateList")
    public Result<Boolean> saveOrUpdateList(@RequestBody List<SapFuncCollectDTO> sapFuncCollectDTOList) {
        return Result.success(sapFormalFuncCollectService.saveOrUpdateList(sapFuncCollectDTOList));
    }

    @OperationCrmlog(description = "【正式SAP方法收藏】-根据ids删除")
    @ApiOperation(value = "根据ids，删除")
    @PostMapping("/deleteByID")
    public Result<Boolean> deleteByID(@RequestBody List<String> ids) {
        return Result.success(sapFormalFuncCollectService.deleteByID(ids));
    }

}