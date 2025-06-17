package com.seg.callMaterial.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.aspect.OperationCrmlog;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import javax.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import com.seg.callMaterial.service.MaterialUserService;
import com.seg.callMaterial.model.vo.MaterialUserVO;
import com.seg.callMaterial.model.dto.MaterialUserDTO;
import com.seg.callMaterial.model.dto.MaterialUserSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;


/**
 * <p>
 *  controller
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-04-10
 */
@Api(tags = "【自动叫料用户】")
@RestController
@RequestMapping("/callMaterial/materialUser")
public class MaterialUserController {
    @Resource
    private MaterialUserService materialUserService;

    @OperationCrmlog(description = "【自动叫料用户】-查询一个",saveResultValue = false)
    @ApiOperation(value = "查询一个")
    @GetMapping("/findOne")
    public Result<MaterialUserVO> findOne(MaterialUserSearchDTO materialUserSearchDTO) {
        return Result.success(materialUserService.findOne(materialUserSearchDTO));
    }

    @OperationCrmlog(description = "【自动叫料用户】-查询清单",saveResultValue = false)
    @ApiOperation(value = "查询清单")
    @GetMapping("/findList")
    public Result<List<MaterialUserVO>> findList(MaterialUserSearchDTO materialUserSearchDTO) {
        return Result.success(materialUserService.findList(materialUserSearchDTO));
    }

    @OperationCrmlog(description = "【自动叫料用户】-查询分页",saveResultValue = false)
    @ApiOperation(value = "查询分页")
    @GetMapping("/findPage")
    public Result<IPage<MaterialUserVO>> findPage(IPageNumDTO iPageNumDTO, MaterialUserSearchDTO materialUserSearchDTO) {
        return Result.success(materialUserService.findPage(iPageNumDTO, materialUserSearchDTO));
    }

    @OperationCrmlog(description = "【自动叫料用户】-批量新增或者更新",saveResultValue = false)
    @ApiOperation(value = "批量新增或者更新")
    @PostMapping("/saveOrUpdateList")
    public Result<Boolean> saveOrUpdateList(@RequestBody List<MaterialUserDTO> materialUserDTOList) {
        return Result.success(materialUserService.saveOrUpdateList(materialUserDTOList));
    }

    @OperationCrmlog(description = "【自动叫料用户】-根据ids删除",saveResultValue = false)
    @ApiOperation(value = "根据ids，删除")
    @PostMapping("/deleteByID")
    public Result<Boolean> deleteByID(@RequestBody List<String> ids) {
        return Result.success(materialUserService.deleteByID(ids));
    }

    @OperationCrmlog(description = "【自动叫料用户】-Excel导入",saveResultValue = false)
    @ApiOperation(value = "Excel导入,mode:insert(新增),covering(覆盖)")
    @PostMapping("/importExcel/{mode}")
    public Result<Boolean> importExcel(MultipartFile file, @PathVariable String mode) throws IOException {
        return Result.success(materialUserService.importExcel(file,mode));
    }

    @OperationCrmlog(description = "【自动叫料用户】-Excel导出",saveResultValue = false)
    @ApiOperation(value = "Excel导出")
    @GetMapping("/exportExcel")
    public Result<Boolean> exportExcel(HttpServletResponse response) throws Exception {
        materialUserService.exportExcel(response);
        return Result.success(true);
    }



    @ApiOperation(value = "获得下拉菜单-用户姓名/用户id label<=userName, value<=id")
    @GetMapping("/getUserNameSelect")
    public Result<List<Map<String, Object>>> getUserNameSelect() {
        return Result.success(materialUserService.getUserNameSelect());
    }







}