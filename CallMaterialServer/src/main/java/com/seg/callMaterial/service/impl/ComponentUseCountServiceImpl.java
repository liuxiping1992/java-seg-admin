package com.seg.callMaterial.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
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
import com.seg.callMaterial.constant.CallKanbanConstant;
import com.seg.callMaterial.constant.ProductionMaterialNeedConstant;
import com.seg.callMaterial.entity.*;
import com.seg.exception.ServiceException;
import com.seg.callMaterial.feign.sap.FeignSapRfcService;
import com.seg.callMaterial.mapper.*;
import com.seg.callMaterial.model.dto.BasePvbInfoSapDTO;
import com.seg.callMaterial.model.dto.ComponentUseCountDTO;
import com.seg.callMaterial.model.dto.ComponentUseCountSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import com.seg.callMaterial.model.vo.AvailabilityStaticMaterial;
import com.seg.callMaterial.model.vo.ComponentUseCountVO;
import com.seg.callMaterial.service.CallKanbanService;
import com.seg.callMaterial.service.ComponentUseCountService;
import com.seg.callMaterial.service.ProductionMaterialNeedService;
import com.seg.sapRFC.model.dto.SAPFunctionDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-02-27
 */
@Service
@DS("callMaterialServer")
public class ComponentUseCountServiceImpl extends ServiceImpl<ComponentUseCountMapper, ComponentUseCountDO> implements ComponentUseCountService {

    @Resource
    private CalculationConfig calculationConfig;

    @Resource
    private ComponentUseCountMapper componentUseCountMapper;
    @Resource
    private ProductionMaterialNeedMapper productionMaterialNeedMapper;
    @Resource
    private BomOutDataMapper bomOutDataMapper;
    @Resource
    private ComponentDatajsonMapper componentDatajsonMapper;
    @Resource
    private BaseKanbanInfoMapper baseKanbanInfoMapper;
    @Resource
    private BasePvbInfoMapper basePvbInfoMapper;

    @Autowired
    private ProductionMaterialNeedService productionMaterialNeedService;
    @Autowired
    private CallKanbanService callKanbanService;

    @Resource
    private FeignSapRfcService feignSapRfcService;

    /**
     * 查询一个
     */
    @Override
    public ComponentUseCountVO findOne(ComponentUseCountSearchDTO searchDTO) {
        LambdaQueryWrapper<ComponentUseCountDO> qw = getQueryWrapper(searchDTO);
        ComponentUseCountDO componentUseCountDO = componentUseCountMapper.selectOne(qw);
        //转VO
        ComponentUseCountVO target = new ComponentUseCountVO();
        BeanUtil.copyProperties(componentUseCountDO, target);
        //这里添加属性
        List<BaseKanbanInfoDO> baseKanbanInfoDOList = baseKanbanInfoMapper.selectList(Wrappers.<BaseKanbanInfoDO>lambdaQuery()
                .eq(BaseKanbanInfoDO::getComponent, target.getComponent())
                .eq(BaseKanbanInfoDO::getPlant, target.getPlant())
                .eq(BaseKanbanInfoDO::getPvbCode, target.getPvbCode()));
        if (!CollectionUtil.isEmpty(baseKanbanInfoDOList)) {
            Double kanbanCount = baseKanbanInfoDOList.get(0).getQuantity();
            target.setRemainCount(NumberUtil.sub(kanbanCount, target.getUseCount()));
        }
        return target;
    }

    /**
     * 查询清单
     */
    @Override
    public List<ComponentUseCountVO> findList(ComponentUseCountSearchDTO searchDTO) {
        LambdaQueryWrapper<ComponentUseCountDO> qw = getQueryWrapper(searchDTO);
        List<ComponentUseCountDO> componentUseCountDOList = componentUseCountMapper.selectList(qw);
        //转VO
        //这里添加属性
        List<ComponentUseCountVO> componentUseCountVOList = BeanUtil.copyToList(componentUseCountDOList, ComponentUseCountVO.class);
        if (!CollectionUtil.isEmpty(componentUseCountVOList)) {
            componentUseCountVOList.forEach(componentUseCountVO -> {
                List<BaseKanbanInfoDO> baseKanbanInfoDOList = baseKanbanInfoMapper.selectList(Wrappers.<BaseKanbanInfoDO>lambdaQuery()
                        .eq(BaseKanbanInfoDO::getComponent, componentUseCountVO.getComponent())
                        .eq(BaseKanbanInfoDO::getPlant, componentUseCountVO.getPlant())
                        .eq(BaseKanbanInfoDO::getPvbCode, componentUseCountVO.getPvbCode()));
                if (!CollectionUtil.isEmpty(baseKanbanInfoDOList)) {
                    Double kanbanCount = baseKanbanInfoDOList.get(0).getQuantity();
                    componentUseCountVO.setRemainCount(NumberUtil.sub(kanbanCount, componentUseCountVO.getUseCount()));
                }
            });
        }
        return componentUseCountVOList;
    }

    /**
     * 查询分页
     */
    @Override
    public IPage<ComponentUseCountVO> findPage(IPageNumDTO iPageNumDTO, ComponentUseCountSearchDTO searchDTO) {
        Page<ComponentUseCountDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        List<ComponentUseCountVO> componentUseCountVOList = this.findList(searchDTO);
        IPage<ComponentUseCountVO> iPage = new Page<>(page.getCurrent(), page.getSize(), page.getTotal());
        iPage.setRecords(componentUseCountVOList);
        return iPage;
    }

    /**
     * 批量新增或者更新
     */
    @Override
    public boolean saveOrUpdateList(List<ComponentUseCountDTO> componentUseCountDTOList) {
        List<ComponentUseCountDO> componentUseCountDOList = BeanUtil.copyToList(componentUseCountDTOList, ComponentUseCountDO.class);
        componentUseCountDOList.forEach(i -> {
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
        return this.saveOrUpdateBatch(componentUseCountDOList);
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
        List<ComponentUseCountDO> componentUseCountDOList = reader.readAll(ComponentUseCountDO.class);

        /*新增*/
        if (StrUtil.similar(mode, "insert") == 1) {
            componentUseCountDOList = componentUseCountDOList.stream()
                    .filter(i -> StrUtil.isEmpty(i.getId()))
                    .collect(Collectors.toList());
            componentUseCountDOList.forEach(i -> {
                i.setCreateTime(new Date());
                i.setUpdateTime(new Date());
            });
            if (componentUseCountDOList.isEmpty()) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "新增的数据为空");
            } else {
                return this.saveOrUpdateBatch(componentUseCountDOList);
            }

            /*覆盖*/
        } else if (StrUtil.similar(mode, "covering") == 1) {
            componentUseCountDOList = componentUseCountDOList.stream()
                    .filter(i -> !StrUtil.isEmpty(i.getId()))
                    .collect(Collectors.toList());
            componentUseCountDOList.forEach(i -> {
                i.setUpdateTime(new Date());                              //修改时间
            });
            if (componentUseCountDOList.isEmpty()) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "覆盖数据为空");
            } else {
                return this.saveOrUpdateBatch(componentUseCountDOList);
            }
        } else {
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "模式错误");
        }
    }

    /**
     * Excel导出
     * WEB使用:
     * window.open("http://localhost:5050/callMaterial/componentUseCount/exportExcel")
     */
    @Override
    public void exportExcel(HttpServletResponse response) throws Exception {

        // 从数据库查询出所有的数据
        List<ComponentUseCountDO> list = this.list();
        // 通过工具类创建writer 写出到磁盘路径
//        ExcelWriter writer = ExcelUtil.getWriter(filesUploadPath + "/ComponentUseCount信息.xlsx");
        // 在内存操作，写出到浏览器
        ExcelWriter writer = ExcelUtil.getWriter(true);

        //自定义标题别名
        writer.addHeaderAlias("lineCode", "产线");
        writer.addHeaderAlias("component", "零件号码");
        writer.addHeaderAlias("plant", "工厂代码");
        writer.addHeaderAlias("pvbCode", "PVB代码/供应区域");
        writer.addHeaderAlias("useCount", "已消耗数量");
        writer.addHeaderAlias("createTime", "创建时间");
        writer.addHeaderAlias("updateTime", "更新时间");
        writer.addHeaderAlias("id", "");

        // 一次性写出list内的对象到excel，使用默认样式，强制输出标题
        writer.write(list, true);

        // 设置浏览器响应的格式
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode("ComponentUseCount信息", "UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");

        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        out.close();
        writer.close();
    }

    /** 计算原材料消耗计数 **/
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean calculateComponentUsage() {
        // 获取未读的物料需求列表
        List<ProductionMaterialNeedDO> pmnList = productionMaterialNeedMapper.selectList(Wrappers.<ProductionMaterialNeedDO>lambdaQuery()
                .eq(ProductionMaterialNeedDO::getState, ProductionMaterialNeedConstant.DATA_STATUS_UNREAD)
                .orderByAsc(ProductionMaterialNeedDO::getUpdateTime));

        if (!CollectionUtil.isEmpty(pmnList)) {
            // 待更新的物料需求记录
            List<ProductionMaterialNeedDO> pmnListUpdate = new ArrayList<>();
            // 待新增的callKanban记录
            List<CallKanbanDO> callKanbanList = new ArrayList<>();

            pmnList.forEach(pmn -> {
                ComponentDatajsonDO componentDatajsonDO = componentDatajsonMapper.selectById(pmn.getDataJsonID());
                // 有效物料看板信息存在，进行下一步计算
                if (componentDatajsonDO != null) {
                    // 成品产量
                    double materialCount = pmn.getQuantity();

                    // 有效物料信息
                    JSONArray availabilityStaticMaterialJSON = JSONUtil.parseArray(componentDatajsonDO.getDataJson());
                    List<AvailabilityStaticMaterial> availabilityStaticMaterialList = availabilityStaticMaterialJSON.toList(AvailabilityStaticMaterial.class);
                    availabilityStaticMaterialList.forEach(asm -> {
                        // 静态物料需求数量
                        double componentQuantity = asm.getQuantity();
                        // 暂定每个零件的不同看板的数量都是一样的
                        double kanbanCount = asm.getBaseKanbanInfoVOs().get(0).getQuantity();
                        // 查询已消耗数量
                        ComponentUseCountDO oldCountDO = componentUseCountMapper.selectOne(Wrappers.<ComponentUseCountDO>lambdaQuery()
                                .eq(ComponentUseCountDO::getComponent, asm.getComponent())
                                .eq(ComponentUseCountDO::getPlant, asm.getPlant())
                                .eq(ComponentUseCountDO::getPvbCode, asm.getBaseKanbanInfoVOs().get(0).getPvbCode()));
                        double useCount = oldCountDO == null ? 0.0 : oldCountDO.getUseCount();

                        // 按计数规则计算 商 和 余数
                        double m = NumberUtil.add(NumberUtil.mul(materialCount, componentQuantity), useCount);
                        int quotient = this.quo(m, kanbanCount);
                        double remainder = this.mod(m, kanbanCount);

                        if (oldCountDO != null) {
                            oldCountDO.setUseCount(remainder);
                            oldCountDO.setUpdateTime(new Date());
                        } else {
                            oldCountDO = ComponentUseCountDO.builder()
                                    .lineCode(pmn.getLineCode())
                                    .component(asm.getComponent())
                                    .plant(pmn.getPlant())
                                    .pvbCode(asm.getBaseKanbanInfoVOs().get(0).getPvbCode())
                                    .useCount(remainder)
                                    .createTime(new Date())
                                    .build();
                        }

                        this.saveOrUpdate(oldCountDO);

                        // 根据 商 生成对应条数的callKanban记录
                        List<CallKanbanDO> callKanbans = this.generateCallKanban(quotient, asm);
                        callKanbanList.addAll(callKanbans);
                    });

                    // 计算过的物料需求记录状态更新为 已读
                    pmn.setState(ProductionMaterialNeedConstant.DATA_STATUS_READ);
                    pmn.setUpdateTime(new Date());
                    pmnListUpdate.add(pmn);
                }
            });

            productionMaterialNeedService.updateBatchById(pmnListUpdate);
            callKanbanService.saveBatch(callKanbanList);

        }
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateRemainCountList(List<ComponentUseCountDTO> componentUseCountDTOList) {
        componentUseCountDTOList.forEach(componentUseCountDTO -> {
            List<BaseKanbanInfoDO> baseKanbanInfoDOList = baseKanbanInfoMapper.selectList(Wrappers.<BaseKanbanInfoDO>lambdaQuery()
                    .eq(BaseKanbanInfoDO::getComponent, componentUseCountDTO.getComponent())
                    .eq(BaseKanbanInfoDO::getPlant, componentUseCountDTO.getPlant())
                    .eq(BaseKanbanInfoDO::getPvbCode, componentUseCountDTO.getPvbCode()));
            if (!CollectionUtil.isEmpty(baseKanbanInfoDOList)) {
                Double kanbanCount = baseKanbanInfoDOList.get(0).getQuantity();
                Double remainder = this.mod(componentUseCountDTO.getRemainCount(), kanbanCount);
                componentUseCountDTO.setUseCount(NumberUtil.sub(remainder, new Double(0.0)) == 0 ? 0.0 : NumberUtil.sub(kanbanCount, remainder));
            }
        });
        List<ComponentUseCountDO> componentUseCountDOList = BeanUtil.copyToList(componentUseCountDTOList, ComponentUseCountDO.class);
        return this.saveOrUpdateBatch(componentUseCountDOList);
    }

    @Override
    public List<ComponentUseCountVO> updateSapRemainCountList(String lineCode, String component) {
        if(StrUtil.isBlank(lineCode)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "缺少lineCode");
        }
        List<BasePvbInfoDO> basePvbInfoDOList = basePvbInfoMapper.selectList(Wrappers.<BasePvbInfoDO>lambdaQuery()
                .eq(BasePvbInfoDO::getLineCode, lineCode));
        if (!CollectionUtil.isEmpty(basePvbInfoDOList)) {
            List<ComponentUseCountVO> componentUseCountVOList = new ArrayList<>();

            for (BasePvbInfoDO pvbInfoDO : basePvbInfoDOList) {
                String pvbCode = pvbInfoDO.getPvbCode();
                JSONObject sapRemainCountObj = this.querySapRemainCount(pvbCode);
                JSONArray sapRemainCountArray = sapRemainCountObj.getByPath("ZKANBAN_PVB_STOCK_TRANSFER.TABLES.ZSTOCK.item", JSONArray.class);
                List<BasePvbInfoSapDTO> basePvbInfoSapDTOList = sapRemainCountArray.toList(BasePvbInfoSapDTO.class);

                // SAP数据 过滤工厂代码
                basePvbInfoSapDTOList = basePvbInfoSapDTOList.stream()
                        .filter(basePvbInfoSapDTO -> calculationConfig.getPlantCode().equals(basePvbInfoSapDTO.getWERKS()))
                        .collect(Collectors.toList());
                // 如果有指定物料
                if(!StrUtil.isBlank(component)){
                    basePvbInfoSapDTOList = basePvbInfoSapDTOList.stream().filter(i ->{
                        return i.getMATNR().equalsIgnoreCase(component);
                    }).collect(Collectors.toList());
                }
                // 查询数据库，并合并SAP数据
                List<ComponentUseCountDO> componentUseCountDOList = componentUseCountMapper.selectList(Wrappers.<ComponentUseCountDO>lambdaQuery()
                        .eq(!StrUtil.isBlank(component), ComponentUseCountDO::getComponent, component)
                        .eq(ComponentUseCountDO::getPvbCode, pvbCode));
                List<ComponentUseCountVO> useCountVOList = this.buildComponentUseCountVOList(lineCode, pvbCode, basePvbInfoSapDTOList, componentUseCountDOList);
                // 获得看板数据，并过滤出在看板中没有的数据
                List<BaseKanbanInfoDO> baseKanbanInfoDOList = baseKanbanInfoMapper.selectList(Wrappers.<BaseKanbanInfoDO>lambdaQuery()
                        .eq(BaseKanbanInfoDO::getPvbCode, pvbCode));
                Map<String, List<BaseKanbanInfoDO>> KanbanInfoMap = baseKanbanInfoDOList.stream()
                        .collect(Collectors.groupingBy(BaseKanbanInfoDO::getComponent));
                useCountVOList = useCountVOList.stream()
                        .filter(i->{
                            List<BaseKanbanInfoDO> tempList = KanbanInfoMap.get(i.getComponent());
                            return !CollectionUtil.isEmpty(tempList);
                        })
                        .collect(Collectors.toList());
                componentUseCountVOList.addAll(useCountVOList);
            }
            return componentUseCountVOList;
        }
        return new ArrayList<>();
    }

    // 求商，m 被除数，n 除数
    private int quo(double m, double n) {
        double floor = Math.floor(NumberUtil.div(m, n));
        return (int) floor;
    }

    // 求余数，m 被除数，n 除数
    private double mod(double m, double n) {
        int quotient = this.quo(m, n);
        return NumberUtil.sub(m, NumberUtil.mul(quotient, n));
    }

    private List<CallKanbanDO> generateCallKanban(int quotient, AvailabilityStaticMaterial asm) {
        List<CallKanbanDO> callKanbanDOList = new ArrayList<>();
        if (quotient > 0) {
            // 生成callKanban记录
            for (int i = 0; i < quotient; i++) {
                CallKanbanDO callKanbanDO = CallKanbanDO.builder()
                        .component(asm.getComponent())
                        .plant(asm.getPlant())
                        .pvbCode(asm.getBaseKanbanInfoVOs().get(0).getPvbCode())
                        .callType(CallKanbanConstant.CALL_TYPE_PROGRAM)
                        .state(CallKanbanConstant.STATE_WAITING)
                        .createTime(new Date())
                        .build();

                callKanbanDOList.add(callKanbanDO);
            }
        }
        return callKanbanDOList;
    }

    private JSONObject querySapRemainCount(String pvbCode) {
        return feignSapRfcService.doAnyFunction(SAPFunctionDto.builder()
                .functionName("ZKANBAN_PVB_STOCK_TRANSFER")
                .inputParamMap(MapUtil.builder(new HashMap<String, String>())
                        .put("STORGAE_BIN", pvbCode)
                        .build())
                .build());
    }

    private List<ComponentUseCountVO> buildComponentUseCountVOList(String lineCode,
                                                                   String pvbCode,
                                                                   List<BasePvbInfoSapDTO> basePvbInfoSapDTOList,
                                                                   List<ComponentUseCountDO> componentUseCountDOList) {

        List<ComponentUseCountVO> componentUseCountVOList = BeanUtil.copyToList(componentUseCountDOList, ComponentUseCountVO.class);

        Map<String, ComponentUseCountVO> componentUseCountVOMap = componentUseCountVOList.stream()
                .collect(Collectors.toMap(ComponentUseCountVO::getComponent, a -> a, (k1, k2) -> k1));

        Map<String, List<BasePvbInfoSapDTO>> basePvbInfoSapGroupMap = basePvbInfoSapDTOList.stream()
                .collect(Collectors.groupingBy(BasePvbInfoSapDTO::getMATNR));


        for (Map.Entry<String, List<BasePvbInfoSapDTO>> stringListEntry : basePvbInfoSapGroupMap.entrySet()) {
            ComponentUseCountVO componentUseCountVO = componentUseCountVOMap.getOrDefault(stringListEntry.getKey(), null);
            if (componentUseCountVO != null) {
                componentUseCountVO.setRemainCount(stringListEntry.getValue().stream().mapToDouble(BasePvbInfoSapDTO::getVERME).sum());
                componentUseCountVO.setUpdateTime(new Date());

                componentUseCountVOMap.put(componentUseCountVO.getComponent(), componentUseCountVO);
            } else {
                ComponentUseCountVO newUseCountVO = new ComponentUseCountVO();
                newUseCountVO.setLineCode(lineCode);
                newUseCountVO.setComponent(stringListEntry.getKey());
                newUseCountVO.setPlant(stringListEntry.getValue().get(0).getWERKS());
                newUseCountVO.setPvbCode(pvbCode);
                newUseCountVO.setUseCount(0.0);
                newUseCountVO.setCreateTime(new Date());
                newUseCountVO.setRemainCount(stringListEntry.getValue().stream().mapToDouble(BasePvbInfoSapDTO::getVERME).sum());

                componentUseCountVOMap.put(newUseCountVO.getComponent(), newUseCountVO);
            }
        }
        return new ArrayList<>(componentUseCountVOMap.values());
    }

    public LambdaQueryWrapper<ComponentUseCountDO> getQueryWrapper(ComponentUseCountSearchDTO searchDTO) {
        return Wrappers.<ComponentUseCountDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getLineCode()), ComponentUseCountDO::getLineCode, searchDTO.getLineCode())
                .eq(!StrUtil.isBlank(searchDTO.getComponent()), ComponentUseCountDO::getComponent, searchDTO.getComponent())
                .eq(!StrUtil.isBlank(searchDTO.getPlant()), ComponentUseCountDO::getPlant, searchDTO.getPlant())
                .eq(!StrUtil.isBlank(searchDTO.getPvbCode()), ComponentUseCountDO::getPvbCode, searchDTO.getPvbCode())
                .eq(searchDTO.getUseCount() != null, ComponentUseCountDO::getUseCount, searchDTO.getUseCount())
                .eq(!StrUtil.isBlank(searchDTO.getId()), ComponentUseCountDO::getId, searchDTO.getId())
                .between(
                        searchDTO.getStartCreateTime() != null && searchDTO.getEndCreateTime() != null,
                        ComponentUseCountDO::getCreateTime, searchDTO.getStartCreateTime(), searchDTO.getEndCreateTime()
                )
                .orderByDesc(ComponentUseCountDO::getCreateTime);
    }

}
