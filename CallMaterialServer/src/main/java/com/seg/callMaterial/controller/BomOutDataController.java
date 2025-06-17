package com.seg.callMaterial.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.aspect.OperationCrmlog;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import javax.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import com.seg.callMaterial.service.BomOutDataService;
import com.seg.callMaterial.model.vo.BomOutDataVO;
import com.seg.callMaterial.model.dto.BomOutDataDTO;
import com.seg.callMaterial.model.dto.BomOutDataSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.model.response.Result;

import javax.servlet.http.HttpServletResponse;
import java.util.List;


/**
 * <p>
 * 整理后的生产bom controller
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-24
 */
@Api(tags = "【整理后的生产bom】")
@RestController
@RequestMapping("/callMaterial/bomOutData")
public class BomOutDataController {
    @Resource
    private BomOutDataService bomOutDataService;

    @OperationCrmlog(description = "【整理后的生产bom】-查询一个",saveResultValue = false)
    @ApiOperation(value = "查询一个")
    @GetMapping("/findOne")
    public Result<BomOutDataVO> findOne(BomOutDataSearchDTO bomOutDataSearchDTO) {
        return Result.success(bomOutDataService.findOne(bomOutDataSearchDTO));
    }

    @OperationCrmlog(description = "【整理后的生产bom】-查询清单",saveResultValue = false)
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<BomOutDataVO>> findList(BomOutDataSearchDTO bomOutDataSearchDTO) {
        return Result.success(bomOutDataService.findList(bomOutDataSearchDTO));
    }

    @OperationCrmlog(description = "【整理后的生产bom】-查询分页",saveResultValue = false)
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<BomOutDataVO>> findPage(IPageNumDTO iPageNumDTO, BomOutDataSearchDTO bomOutDataSearchDTO) {
        return Result.success(bomOutDataService.findPage(iPageNumDTO, bomOutDataSearchDTO));
    }

    @OperationCrmlog(description = "【整理后的生产bom】-批量新增",saveResultValue = false)
    @ApiOperation(value = "批量新增")
    @PostMapping("/saveList")
    public Result<Boolean> saveList(@RequestBody List<BomOutDataDTO> bomOutDataDTOList) {
        return Result.success(bomOutDataService.saveList(bomOutDataDTOList));
    }

    @OperationCrmlog(description = "【整理后的生产bom】-Excel导出",saveResultValue = false)
    @ApiOperation(value = "Excel导出")
    @GetMapping("/exportExcel")
    public Result<Boolean> exportExcel(HttpServletResponse response) throws Exception {
        bomOutDataService.exportExcel(response);
        return Result.success(true);
    }

    @OperationCrmlog(description = "【整理后的生产bom】-重新获取BOM数据，并更新到DB中")
    @ApiOperation(value = "重新获取BOM数据，并更新到DB中")
    @GetMapping("/regainDB")
    public Result<Boolean> regainDB() {
        return Result.success(bomOutDataService.regainDB());
    }

}