package com.seg.callMaterial.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.callMaterial.config.CalculationConfig;
import com.seg.callMaterial.constant.ProductionMaterialNeedConstant;
import com.seg.callMaterial.entity.ProductionMaterialNeedDO;
import com.seg.exception.ServiceException;
import com.seg.callMaterial.handler.ProductionMaterialNeedHandler;
import com.seg.callMaterial.mapper.ProductionMaterialNeedMapper;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.callMaterial.model.dto.ProductionMaterialNeedDTO;
import com.seg.callMaterial.model.dto.ProductionMaterialNeedSearchDTO;
import com.seg.model.response.Result;
import com.seg.callMaterial.model.vo.ProductionMaterialNeedVO;
import com.seg.callMaterial.service.ProductionMaterialNeedService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 产品总成需求 服务实现类
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-02-27
 */
@Service
@DS("callMaterialServer")
public class ProductionMaterialNeedServiceImpl extends ServiceImpl<ProductionMaterialNeedMapper, ProductionMaterialNeedDO> implements ProductionMaterialNeedService {

    @Resource
    private CalculationConfig calculationConfig;

    @Resource
    private ProductionMaterialNeedMapper productionMaterialNeedMapper;

    /**
     * 查询一个
     */
    @Override
    public ProductionMaterialNeedVO findOne(ProductionMaterialNeedSearchDTO searchDTO) {
        LambdaQueryWrapper<ProductionMaterialNeedDO> qw = getQueryWrapper(searchDTO);
        ProductionMaterialNeedDO productionMaterialNeedDO = productionMaterialNeedMapper.selectOne(qw);
        //转VO
        //这里添加属性
        return ProductionMaterialNeedHandler.copy2ProductionMaterialNeedVO(productionMaterialNeedDO);
    }

    /**
     * 查询清单
     */
    @Override
    public List<ProductionMaterialNeedVO> findList(ProductionMaterialNeedSearchDTO searchDTO) {
        LambdaQueryWrapper<ProductionMaterialNeedDO> qw = getQueryWrapper(searchDTO);
        List<ProductionMaterialNeedDO> productionMaterialNeedDOList = productionMaterialNeedMapper.selectList(qw);
        //转VO
        //这里添加属性
        return ProductionMaterialNeedHandler.copyList2ProductionMaterialNeedVO(productionMaterialNeedDOList);
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<ProductionMaterialNeedVO> findPage(IPageNumDTO iPageNumDTO, ProductionMaterialNeedSearchDTO searchDTO) {
        Page<ProductionMaterialNeedDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<ProductionMaterialNeedDO> qw = getQueryWrapper(searchDTO);
        IPage<ProductionMaterialNeedDO> iPageProductionMaterialNeedDO = this.page(page, qw);
        return iPageProductionMaterialNeedDO.convert(ProductionMaterialNeedHandler::copy2ProductionMaterialNeedVO);
    }

    /**
     * 添加补偿总成需求
     */
    @Override
    public boolean addTypeIsManual(ProductionMaterialNeedDTO productionMaterialNeedDTO) {
        ProductionMaterialNeedDO productionMaterialNeedDO = BeanUtil.copyProperties(productionMaterialNeedDTO, ProductionMaterialNeedDO.class);
        productionMaterialNeedDO.setState(ProductionMaterialNeedConstant.DATA_STATUS_UNREAD);
        productionMaterialNeedDO.setType(ProductionMaterialNeedConstant.DATA_TYPE_MANUAL);
        productionMaterialNeedDO.setPlant(calculationConfig.getPlantCode());
        productionMaterialNeedDO.setStartTime(new Date());
        productionMaterialNeedDO.setEndTime(new Date());
        productionMaterialNeedDO.setCreateTime(new Date());
        productionMaterialNeedDO.setUpdateTime(new Date());
        return this.save(productionMaterialNeedDO);
    }


    /**
     * 批量新增或者更新
     */
    @Override
    public boolean saveOrUpdateList(List<ProductionMaterialNeedDTO> productionMaterialNeedDTOList) {
        List<ProductionMaterialNeedDO> productionMaterialNeedDOList = BeanUtil.copyToList(productionMaterialNeedDTOList, ProductionMaterialNeedDO.class);
        productionMaterialNeedDOList.forEach(i -> {
            /*更新*/
            if (!StrUtil.isBlankIfStr(i.getId())) {
                i.setCreateTime(null);
                i.setUpdateTime(new Date());
                /*新建*/
            } else {
                i.setCreateTime(new Date());
                i.setUpdateTime(new Date());
            }
        });
        return this.saveOrUpdateBatch(productionMaterialNeedDOList);
    }


    /**
     * 根据ids，删除
     */
    @Override
    public boolean deleteByID(List<String> ids) {
        return this.removeBatchByIds(ids);
    }


    /**
     * Excel导入,mode:insert(新增),covering(覆盖)
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean importExcel(MultipartFile file, String mode) throws IOException {
        InputStream inputStream = file.getInputStream();
        ExcelReader reader = ExcelUtil.getReader(inputStream);
        // 通过 javabean的方式读取Excel内的对象，但是要求表头必须是英文，跟javabean的属性要对应起来
        List<ProductionMaterialNeedDO> productionMaterialNeedDOList = reader.readAll(ProductionMaterialNeedDO.class);

        /*新增*/
        if (StrUtil.similar(mode, "insert") == 1) {
            productionMaterialNeedDOList = productionMaterialNeedDOList.stream()
                    .filter(i -> StrUtil.isEmpty(i.getId()))
                    .collect(Collectors.toList());
            productionMaterialNeedDOList.forEach(i -> {
                i.setCreateTime(new Date());
                i.setUpdateTime(new Date());
            });
            if (productionMaterialNeedDOList.isEmpty()) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "新增的数据为空");
            } else {
                return this.saveOrUpdateBatch(productionMaterialNeedDOList);
            }

            /*覆盖*/
        } else if (StrUtil.similar(mode, "covering") == 1) {
            productionMaterialNeedDOList = productionMaterialNeedDOList.stream()
                    .filter(i -> !StrUtil.isEmpty(i.getId()))
                    .collect(Collectors.toList());
            productionMaterialNeedDOList.forEach(i -> {
                i.setUpdateTime(new Date());                              //修改时间
            });
            if (productionMaterialNeedDOList.isEmpty()) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "覆盖数据为空");
            } else {
                return this.saveOrUpdateBatch(productionMaterialNeedDOList);
            }
        } else {
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "模式错误");
        }
    }


    /**
     * Excel导出
     * WEB使用:
     * window.open("http://localhost:5050/callMaterial/productionMaterialNeed/exportExcel")
     */
    @Override
    public void exportExcel(HttpServletResponse response) throws Exception {

        // 从数据库查询出所有的数据
        List<ProductionMaterialNeedDO> list = this.list();
        // 通过工具类创建writer 写出到磁盘路径
//        ExcelWriter writer = ExcelUtil.getWriter(filesUploadPath + "/ProductionMaterialNeed信息.xlsx");
        // 在内存操作，写出到浏览器
        ExcelWriter writer = ExcelUtil.getWriter(true);

        //自定义标题别名
        writer.addHeaderAlias("id", "id");
        writer.addHeaderAlias("plant", "工厂代码");
        writer.addHeaderAlias("lineCode", "产线");
        writer.addHeaderAlias("material", "产品总成号码");
        writer.addHeaderAlias("dataJsonID", "有效物料看板信息缓存表ID");
        writer.addHeaderAlias("type", "类型 1.程序 2.补偿");
        writer.addHeaderAlias("state", "状态 1.未读 2.已读");
        writer.addHeaderAlias("quantity", "成品产量");
        writer.addHeaderAlias("startTime", "成品产量查询的开始时间");
        writer.addHeaderAlias("endTime", "成品产量查询的结束时间");
        writer.addHeaderAlias("createTime", "创建时间");
        writer.addHeaderAlias("updateTime", "更新时间");

        // 一次性写出list内的对象到excel，使用默认样式，强制输出标题
        writer.write(list, true);

        // 设置浏览器响应的格式
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode("ProductionMaterialNeed信息", "UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");

        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        out.close();
        writer.close();
    }


    public LambdaQueryWrapper<ProductionMaterialNeedDO> getQueryWrapper(ProductionMaterialNeedSearchDTO searchDTO) {
        return Wrappers.<ProductionMaterialNeedDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getId()), ProductionMaterialNeedDO::getId, searchDTO.getId())
                .eq(!StrUtil.isBlank(searchDTO.getPlant()), ProductionMaterialNeedDO::getPlant, searchDTO.getPlant())
                .eq(!StrUtil.isBlank(searchDTO.getLineCode()), ProductionMaterialNeedDO::getLineCode, searchDTO.getLineCode())
                .eq(!StrUtil.isBlank(searchDTO.getMaterial()), ProductionMaterialNeedDO::getMaterial, searchDTO.getMaterial())
                .eq(!StrUtil.isBlank(searchDTO.getDataJsonID()), ProductionMaterialNeedDO::getDataJsonID, searchDTO.getDataJsonID())
                .eq(searchDTO.getType() != null, ProductionMaterialNeedDO::getType, searchDTO.getType())
                .eq(searchDTO.getState() != null, ProductionMaterialNeedDO::getState, searchDTO.getState())
                .eq(searchDTO.getQuantity() != null, ProductionMaterialNeedDO::getQuantity, searchDTO.getQuantity())
                .between(
                        searchDTO.getStartCreateTime() != null && searchDTO.getEndCreateTime() != null,
                        ProductionMaterialNeedDO::getCreateTime, searchDTO.getStartCreateTime(), searchDTO.getEndCreateTime()
                )
                .orderByDesc(ProductionMaterialNeedDO::getCreateTime);
    }


}


