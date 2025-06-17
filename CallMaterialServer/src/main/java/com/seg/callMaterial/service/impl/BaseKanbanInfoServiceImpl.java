package com.seg.callMaterial.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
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
import com.seg.callMaterial.entity.BaseKanbanInfoDO;
import com.seg.exception.ServiceException;
import com.seg.callMaterial.feign.sap.FeignSapRfcService;
import com.seg.callMaterial.handler.BaseKanbanInfoHandler;
import com.seg.callMaterial.mapper.BaseKanbanInfoMapper;
import com.seg.callMaterial.model.dto.BaseKanbanInfoDTO;
import com.seg.callMaterial.model.dto.BaseKanbanInfoSapDTO;
import com.seg.callMaterial.model.dto.BaseKanbanInfoSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import com.seg.callMaterial.model.vo.BaseKanbanInfoVO;
import com.seg.callMaterial.service.BaseKanbanInfoService;
import com.seg.sapRFC.model.dto.SAPFunctionDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static java.util.stream.Collectors.toList;

/**
 * <p>
 * 看板基础信息 服务实现类
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-01-25
 */
@Service
@DS("callMaterialServer")
public class BaseKanbanInfoServiceImpl extends ServiceImpl<BaseKanbanInfoMapper, BaseKanbanInfoDO> implements BaseKanbanInfoService {

    @Resource
    private CalculationConfig calculationConfig;

    @Resource
    private BaseKanbanInfoMapper baseKanbanInfoMapper;

    @Resource
    private FeignSapRfcService feignSapRfcService;

    private static final Logger sapRfcLogger = LoggerFactory.getLogger("SAP_RFC_LOGGER");

    /**
     * 查询一个
     */
    @Override
    public BaseKanbanInfoVO findOne(BaseKanbanInfoSearchDTO searchDTO) {
        LambdaQueryWrapper<BaseKanbanInfoDO> qw = getQueryWrapper(searchDTO);
        BaseKanbanInfoDO baseKanbanInfoDO = baseKanbanInfoMapper.selectOne(qw);
        //转VO
        //这里添加属性
        return BaseKanbanInfoHandler.copy2BaseKanbanInfoVO(baseKanbanInfoDO);
    }

    /**
     * 查询清单
     */
    @Override
    public List<BaseKanbanInfoVO> findList(BaseKanbanInfoSearchDTO searchDTO) {
        LambdaQueryWrapper<BaseKanbanInfoDO> qw = getQueryWrapper(searchDTO);
        List<BaseKanbanInfoDO> baseKanbanInfoDOList = baseKanbanInfoMapper.selectList(qw);
        //转VO
        //这里添加属性
        return BaseKanbanInfoHandler.copyList2BaseKanbanInfoVO(baseKanbanInfoDOList);
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<BaseKanbanInfoVO> findPage(IPageNumDTO iPageNumDTO, BaseKanbanInfoSearchDTO searchDTO) {
        Page<BaseKanbanInfoDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<BaseKanbanInfoDO> qw = getQueryWrapper(searchDTO);
        IPage<BaseKanbanInfoDO> iPageBaseKanbanInfoDO = this.page(page, qw);
        return iPageBaseKanbanInfoDO.convert(BaseKanbanInfoHandler::copy2BaseKanbanInfoVO);
    }


    /**
     * 批量新增或者更新
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveOrUpdateList(List<BaseKanbanInfoDTO> baseKanbanInfoDTOList) {
        List<BaseKanbanInfoDO> baseKanbanInfoDOList = BeanUtil.copyToList(baseKanbanInfoDTOList, BaseKanbanInfoDO.class);
        if (baseKanbanInfoDOList.size() == 0) {
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "没有需要更新或新增的数据！");
        }
        return this.saveOrUpdateBatch(baseKanbanInfoDOList);
    }

    /** 从SAP批量新增或者更新看板基础信息 **/
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveOrUpdateSapKanbanList() {
        sapRfcLogger.info("开始同步看板数据");
        JSONObject sapBaseKanbanObj = this.queryBaseKanbanFromSAP();
        JSONArray sapBaseKanbanArray = sapBaseKanbanObj.getByPath("ZKANBAN_BOARD_MASTER_TRANSFER.TABLES.ZSTOCK.item", JSONArray.class);
        List<BaseKanbanInfoSapDTO> baseKanbanInfoSapList = sapBaseKanbanArray.toList(BaseKanbanInfoSapDTO.class);
        List<BaseKanbanInfoDO> baseKanbanInfoDOList = this.buildBaseKanbanInfo(baseKanbanInfoSapList);
        if (baseKanbanInfoDOList.size() == 0) {
            sapRfcLogger.warn("没有需要更新或新增的看板数据");
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "没有需要更新或新增的数据！");
        }
        this.remove(Wrappers.lambdaQuery());
        boolean flag = this.saveBatch(baseKanbanInfoDOList);
        sapRfcLogger.info("看板数据同步完成");
        return flag;
    }

    private List<BaseKanbanInfoDO> buildBaseKanbanInfo(List<BaseKanbanInfoSapDTO> baseKanbanInfoSapList) {
        List<BaseKanbanInfoDO> baseKanbanInfoDOList = new ArrayList<>();
        for (BaseKanbanInfoSapDTO baseKanbanInfoSapDTO : baseKanbanInfoSapList) {
            BaseKanbanInfoDO baseKanbanInfoDO = new BaseKanbanInfoDO();

            baseKanbanInfoDO.setKanbanCode(baseKanbanInfoSapDTO.getPKKEY());
            baseKanbanInfoDO.setComponent(baseKanbanInfoSapDTO.getMATNR());
            baseKanbanInfoDO.setPlant(baseKanbanInfoSapDTO.getWERKS());
            String pvbCode = baseKanbanInfoSapDTO.getPRVBE();
            if(!StrUtil.isBlank(pvbCode)){
                pvbCode =  pvbCode.substring(0, pvbCode.length() - 1);
            }
            baseKanbanInfoDO.setPvbCode(pvbCode);
            baseKanbanInfoDO.setQuantity(baseKanbanInfoSapDTO.getBEHMG());
            baseKanbanInfoDO.setUnits(baseKanbanInfoSapDTO.getMEINS());

            baseKanbanInfoDOList.add(baseKanbanInfoDO);
        }
        return baseKanbanInfoDOList;
    }

    private JSONObject queryBaseKanbanFromSAP() {
        return feignSapRfcService.doAnyFunction(SAPFunctionDto.builder()
                .functionName("ZKANBAN_BOARD_MASTER_TRANSFER")
                .inputParamMap(MapUtil.builder(new HashMap<String, String>())
                        .put("PLANT", calculationConfig.getPlantCode())
                        .build())
                .build());
    }

    /**
     * 根据ids，删除
     */
    @Override
    public boolean deleteByID(List<String> ids) {
        return this.removeBatchByIds(ids);
    }


    /**
     * Excle导入,mode:insert(新增),covering(覆盖)
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean importExcle(MultipartFile file, String mode) throws IOException {
        InputStream inputStream = file.getInputStream();
        ExcelReader reader = ExcelUtil.getReader(inputStream);
        // 通过 javabean的方式读取Excel内的对象，但是要求表头必须是英文，跟javabean的属性要对应起来
        List<BaseKanbanInfoDO> baseKanbanInfoDOList = reader.readAll(BaseKanbanInfoDO.class);
        /*新增*/
        if (StrUtil.similar(mode, "insert") == 1) {
            try {
                baseKanbanInfoDOList = baseKanbanInfoDOList.stream().peek(p -> {
                    String tmpRegex = "K$"; //PS:去重最后一位K
                    String pvbCode = p.getPvbCode().replaceAll(tmpRegex, "");
                    p.setPvbCode(pvbCode);
                }).collect(toList());
                this.saveBatch(baseKanbanInfoDOList);
            } catch (Exception e) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "新增时，数据源错误！请确认数据源！");
            }

            /*覆盖*/
        } else if (StrUtil.similar(mode, "covering") == 1) {
            try {
                this.updateBatchById(baseKanbanInfoDOList);
            } catch (Exception e) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "更新时，数据源错误！请确认数据源！");
            }
        } else {
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "模式错误");
        }
        return true;
    }


    /**
     * Excle导出
     * WEB使用:
     * window.open("http://localhost:5050/callMaterial/baseKanbanInfo/exportExcle")
     */
    @Override
    public void exportExcle(HttpServletResponse response) throws Exception {

        // 从数据库查询出所有的数据
        List<BaseKanbanInfoDO> list = this.list();
        // 通过工具类创建writer 写出到磁盘路径
//        ExcelWriter writer = ExcelUtil.getWriter(filesUploadPath + "/BaseKanbanInfo信息.xlsx");
        // 在内存操作，写出到浏览器
        ExcelWriter writer = ExcelUtil.getWriter(true);

        //自定义标题别名
        writer.addHeaderAlias("kanbanCode", "Kanban号");
        writer.addHeaderAlias("component", "零件号码");
        writer.addHeaderAlias("plant", "工厂代码");
        writer.addHeaderAlias("pvbCode", "PVB代码");
        writer.addHeaderAlias("quantity", "数量");
        writer.addHeaderAlias("units", "单位");

        // 一次性写出list内的对象到excel，使用默认样式，强制输出标题
        writer.write(list, true);

        // 设置浏览器响应的格式
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode("BaseKanbanInfo信息", "UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");

        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        out.close();
        writer.close();
    }


    public LambdaQueryWrapper<BaseKanbanInfoDO> getQueryWrapper(BaseKanbanInfoSearchDTO searchDTO) {
        return Wrappers.<BaseKanbanInfoDO>lambdaQuery()
                .like(!StrUtil.isBlank(searchDTO.getKanbanCode()), BaseKanbanInfoDO::getKanbanCode, searchDTO.getKanbanCode())
                .like(!StrUtil.isBlank(searchDTO.getComponent()), BaseKanbanInfoDO::getComponent, searchDTO.getComponent())
                .eq(!StrUtil.isBlank(searchDTO.getPlant()), BaseKanbanInfoDO::getPlant, searchDTO.getPlant())
                .like(!StrUtil.isBlank(searchDTO.getPvbCode()), BaseKanbanInfoDO::getPvbCode, searchDTO.getPvbCode())
                .eq(searchDTO.getQuantity() != null, BaseKanbanInfoDO::getQuantity, searchDTO.getQuantity())
                .eq(!StrUtil.isBlank(searchDTO.getUnits()), BaseKanbanInfoDO::getUnits, searchDTO.getUnits())
                .orderByAsc(BaseKanbanInfoDO::getComponent)
                .orderByAsc(BaseKanbanInfoDO::getKanbanCode);
    }


}


