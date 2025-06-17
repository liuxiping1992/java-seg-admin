package com.seg.callMaterial.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.aspect.OperationCrmlog;
import com.seg.callMaterial.model.dto.BasePvbInfoSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.callMaterial.model.dto.RelPvbUserDTO;
import com.seg.model.response.Result;
import com.seg.callMaterial.model.vo.RelPvbUserVO;
import com.seg.callMaterial.service.RelPvbUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import javax.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import java.util.List;


/**
 * <p>
 * controller
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-03-27
 */
@Api(tags = "【PVB和自动叫料用户的关联】")
@RestController
@RequestMapping("/callMaterial/relPvbUser")
public class RelPvbUserController {
    @Resource
    private RelPvbUserService relPvbUserService;

    @OperationCrmlog(description = "【PVB和自动叫料用户的关联】-查询清单", saveResultValue = false)
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<RelPvbUserVO>> findList(BasePvbInfoSearchDTO searchDTO) {
        return Result.success(relPvbUserService.findList(searchDTO));
    }

    @OperationCrmlog(description = "【PVB和自动叫料用户的关联】-查询分页", saveResultValue = false)
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<RelPvbUserVO>> findPage(IPageNumDTO iPageNumDTO, BasePvbInfoSearchDTO searchDTO) {
        return Result.success(relPvbUserService.findPage(iPageNumDTO, searchDTO));
    }

    @OperationCrmlog(description = "【PVB和自动叫料用户的关联】-批量新增或者更新", saveResultValue = false)
    @ApiOperation(value = "批量新增或者更新")
    @PostMapping("/saveOrUpdateList")
    public Result<Boolean> saveOrUpdateList(@RequestBody List<RelPvbUserDTO> saveList) {
        return Result.success(relPvbUserService.saveOrUpdateList(saveList));
    }


}