package com.seg.callMaterial.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.seg.callMaterial.config.CalculationConfig;
import com.seg.callMaterial.constant.CallKanbanConstant;
import com.seg.callMaterial.constant.LineMaterialStatusConstant;
import com.seg.callMaterial.constant.ProductionMaterialNeedConstant;
import com.seg.callMaterial.constant.RedisKeyConstant;
import com.seg.callMaterial.entity.*;
import com.seg.exception.ServiceException;
import com.seg.callMaterial.feign.traceability.FeignTraceabilityService;
import com.seg.callMaterial.handler.BomOutDataHandler;
import com.seg.callMaterial.mapper.*;
import com.seg.callMaterial.model.dto.*;
import com.seg.model.response.Result;
import com.seg.callMaterial.model.vo.*;
import com.seg.callMaterial.service.*;
import com.seg.callMaterial.util.RedisUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toSet;

@Service
@DS("callMaterialServer")
public class GeneralManageServiceImpl implements GeneralManageService {

    @Resource
    private CalculationConfig calculationConfig;
    @Resource
    private RedisUtils redisUtils;
    @Value("${token.expire.seconds}")
    private Integer expireSeconds;
    @Resource
    private BomOutDataMapper bomOutDataMapper;
    @Resource
    private BasePvbInfoMapper basePvbInfoMapper;
    @Resource
    private BaseKanbanInfoMapper baseKanbanInfoMapper;
    @Resource
    private BomOutDataHandler bomOutDataHandler;
    @Resource
    private FilterBomDataMapper filterBomDataMapper;
    @Resource
    private ComponentDatajsonService componentDatajsonService;
    @Resource
    private LineMaterialStatusService lineMaterialStatusService;
    @Resource
    private LineMaterialRecordService lineMaterialRecordService;
    @Resource
    private ProductionMaterialNeedService productionMaterialNeedService;
    @Resource
    private ComponentUseCountService componentUseCountService;
    @Resource
    private FeignTraceabilityService feignTraceabilityService;
    @Resource
    private CallKanbanService callKanbanService;
    @Resource
    private BasePvbInfoService basePvbInfoService;

    /**
     * 获得所有产线和总成的ValueLable
     */
    @Override
    public List<ValueLablelVO> getLineCodeMaterialLableVO() {
        Map<String,List<String>> out = this.getlineCodeMaterialList();
        List<ValueLablelVO> lineCodeMaterialLable = new ArrayList<>();
        for (Map.Entry<String, List<String>> entry : out.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            List<ValueLablelVO> children = new ArrayList<>();
            for(String v : value){
                children.add(ValueLablelVO.builder().label(v).value(v).children(null).build());
            }
            lineCodeMaterialLable.add(ValueLablelVO.builder().label(key).value(key).children(children).build());
        }
        return lineCodeMaterialLable;
    }

    /**
     * 从Redis获得所有产线和总成的ValueLable
     */
    @Override
    @SuppressWarnings("unchecked")
    public List<ValueLablelVO> getLineCodeMaterialLableVOByRedis() {
//        redisUtils.del(RedisKeyConstant.REDIS_LINE_MATERIAL_LABLE_KEY);
        List<ValueLablelVO> lineCodeMaterialLable = new ArrayList<>();
        boolean isHas = redisUtils.hasKey(RedisKeyConstant.REDIS_LINE_MATERIAL_LABLE_KEY);
        if(isHas){
            lineCodeMaterialLable = (List<ValueLablelVO>) redisUtils.get(RedisKeyConstant.REDIS_LINE_MATERIAL_LABLE_KEY);
        }else {
            Map<String,List<String>> out = this.getlineCodeMaterialList();
            for (Map.Entry<String, List<String>> entry : out.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                List<ValueLablelVO> children = new ArrayList<>();
                for(String v : value){
                    children.add(ValueLablelVO.builder().label(v).value(v).children(null).build());
                }
                lineCodeMaterialLable.add(ValueLablelVO.builder().label(key).value(key).children(children).build());
            }
            redisUtils.set(RedisKeyConstant.REDIS_LINE_MATERIAL_LABLE_KEY,lineCodeMaterialLable,expireSeconds);
        }
        return lineCodeMaterialLable;
    }


    /**
     * 查询生产BOM叫料清单
     */
    @Override
    public List<ProductionBOMCallMaterialVO> findProductionBOMCallMaterialList(BomOutDataSearchDTO searchDTO) {
        List<BomOutDataDO> bomOutDataDOList = bomOutDataMapper.selectList(Wrappers.<BomOutDataDO>lambdaQuery()
                    .like(!StrUtil.isBlank(searchDTO.getMaterial()), BomOutDataDO::getMaterial, searchDTO.getMaterial())
                    .eq(!StrUtil.isBlank(searchDTO.getPlant()), BomOutDataDO::getPlant, searchDTO.getPlant())
                    .eq(!StrUtil.isBlank(searchDTO.getUnits()), BomOutDataDO::getUnits, searchDTO.getUnits())
                    .like(!StrUtil.isBlank(searchDTO.getComponent()), BomOutDataDO::getComponent, searchDTO.getComponent())
                    .orderByAsc(BomOutDataDO::getMaterial)
                    .orderByAsc(BomOutDataDO::getComponent));
        List<ProductionBOMCallMaterialVO> productionBOMCallMaterialVOList = bomOutDataHandler.copyList2ProductionBOMCallMaterialVO(bomOutDataDOList);
        return productionBOMCallMaterialVOList;
    }

    /**
     * 查询生产BOM叫料分页
     */
    @Override
    public IPage<ProductionBOMCallMaterialVO> findProductionBOMCallMaterialPage(IPageNumDTO iPageNumDTO, BomOutDataSearchDTO searchDTO) {
        Page<BomOutDataDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        bomOutDataMapper.selectPage(page, Wrappers.<BomOutDataDO>lambdaQuery()
                .like(!StrUtil.isBlank(searchDTO.getMaterial()), BomOutDataDO::getMaterial, searchDTO.getMaterial())
                .eq(!StrUtil.isBlank(searchDTO.getPlant()), BomOutDataDO::getPlant, searchDTO.getPlant())
                .eq(!StrUtil.isBlank(searchDTO.getUnits()), BomOutDataDO::getUnits, searchDTO.getUnits())
                .like(!StrUtil.isBlank(searchDTO.getComponent()), BomOutDataDO::getComponent, searchDTO.getComponent())
                .orderByAsc(BomOutDataDO::getMaterial)
                .orderByAsc(BomOutDataDO::getComponent));
        List<ProductionBOMCallMaterialVO> records = bomOutDataHandler.copyList2ProductionBOMCallMaterialVO(page.getRecords());
        IPage<ProductionBOMCallMaterialVO> iPage = new Page<>(page.getCurrent(), page.getSize(), page.getTotal());
        iPage.setRecords(records);
        return iPage;
    }

    /**
     * 查询静态物料有效性清单
     */
    @Override
    public List<AvailabilityStaticMaterial> findAvailabilityStaticMaterialList(AvailabilitySearchDTO searchDTO) {
        String lineCode = searchDTO.getLineCode();
        String material = searchDTO.getMaterial();
        if(StrUtil.isBlank(lineCode)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "产线代码不能为空！");
        }
        if(StrUtil.isBlank(material)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "产品总成号码不能为空！");
        }

        /** 根据产线代码,获得==>PVB代码 **/
        List<BasePvbInfoDO> basePvbInfoDOList = basePvbInfoMapper.selectList(Wrappers.<BasePvbInfoDO>lambdaQuery()
                .eq(!StrUtil.isBlank(lineCode),BasePvbInfoDO::getLineCode, lineCode));
        Set<String> pvbCodeList = basePvbInfoDOList.stream().map(BasePvbInfoDO::getPvbCode).collect(toSet());
        if(ObjectUtil.isEmpty(pvbCodeList)){
            return new ArrayList<>(); // 没有PVB代码
        }

        /** 根据产品总成号码, 获得==>
         * bomOutDataDOList (生产物料),
         * componentSet (生产物料的零件号码)
         * **/
        List<BomOutDataDO> bomOutDataDOList = bomOutDataMapper.selectList(Wrappers.<BomOutDataDO>lambdaQuery()
                .eq(BomOutDataDO::getMaterial, material)
                .orderByAsc(BomOutDataDO::getMaterial)
                .orderByAsc(BomOutDataDO::getComponent));
        if(ObjectUtil.isEmpty(bomOutDataDOList)){
            return new ArrayList<>(); // 没有生产物料
        }
        Set<String> componentSet = bomOutDataDOList.stream().map(BomOutDataDO::getComponent).collect(toSet());

        /** 根据PVB代码 和 生产物料的零件号码,获得==>
         * map_kanbanList (kanban的分组By零件号码)
         * **/
        Map<String, List<BaseKanbanInfoVO>> map_kanbanList = new HashMap<>();   // kanban的分组By零件号码
        List<BaseKanbanInfoDO> baseKanbanInfoDOList = baseKanbanInfoMapper.selectList(Wrappers.<BaseKanbanInfoDO>lambdaQuery()
                .in(BaseKanbanInfoDO::getPvbCode, pvbCodeList)
                .in(BaseKanbanInfoDO::getComponent, componentSet)
                .orderByAsc(BaseKanbanInfoDO::getPvbCode)
                .orderByAsc(BaseKanbanInfoDO::getComponent));
        List<BaseKanbanInfoVO> baseKanbanInfoVOList = BeanUtil.copyToList(baseKanbanInfoDOList, BaseKanbanInfoVO.class);
        if(!ObjectUtil.isEmpty(baseKanbanInfoDOList)){
            map_kanbanList = baseKanbanInfoVOList.stream().collect(Collectors.groupingBy(BaseKanbanInfoVO::getComponent));
        }

        /** 数据整合 **/
        List<AvailabilityStaticMaterial> outList = BeanUtil.copyToList(bomOutDataDOList, AvailabilityStaticMaterial.class);
        Map<String, FilterBomDataDO> map_filterList = new HashMap<>();
        Set<String> materials = outList.stream().map(AvailabilityStaticMaterial::getMaterial).collect(toSet());     //产品总成号码
        Set<String> components = outList.stream().map(AvailabilityStaticMaterial::getComponent).collect(toSet());   //零件号码
        if (materials.size() > 0 || components.size() > 0) {
            List<FilterBomDataDO> filterList = filterBomDataMapper.selectList(Wrappers.<FilterBomDataDO>lambdaQuery()
                    .in(!ObjectUtil.isEmpty(materials), FilterBomDataDO::getMaterial, materials)
                    .in(!ObjectUtil.isEmpty(materials), FilterBomDataDO::getComponent, components)
                    .orderByAsc(FilterBomDataDO::getMaterial)
                    .orderByAsc(FilterBomDataDO::getComponent));
            map_filterList = filterList.stream().collect(Collectors.toMap(p-> p.getMaterial()+":"+p.getComponent(), p -> p));
        }
        Map<String, FilterBomDataDO> finalMap_filterList = map_filterList;
        Map<String, List<BaseKanbanInfoVO>> finalMap_kanbanList = map_kanbanList;
        outList.forEach(vo->{
            String key = vo.getMaterial()+":"+vo.getComponent();
            FilterBomDataDO filterBomDataDO = finalMap_filterList.get(key);
            if(filterBomDataDO != null){
                vo.setFilterId(filterBomDataDO.getId());
                vo.setActive(filterBomDataDO.getActive());
                List<BaseKanbanInfoVO> kanbanInfoVOs = finalMap_kanbanList.get(vo.getComponent());
                if(ObjectUtil.isEmpty(kanbanInfoVOs)){
                    vo.setBaseKanbanInfoVOs(new ArrayList<>());
                }else{
                    vo.setBaseKanbanInfoVOs(kanbanInfoVOs);
                }
            }else{
                vo.setFilterId(null);
                vo.setActive(0);
                List<BaseKanbanInfoVO> kanbanInfoVOs = finalMap_kanbanList.get(vo.getComponent());
                if(ObjectUtil.isEmpty(kanbanInfoVOs)){
                    vo.setBaseKanbanInfoVOs(new ArrayList<>());
                }else{
                    vo.setBaseKanbanInfoVOs(kanbanInfoVOs);
                }
            }
            vo.setKanbanCount(vo.getBaseKanbanInfoVOs().size());
        });
        return outList.stream().filter(i->i.getKanbanCount()>0).collect(Collectors.toList());
    }

    /**
     * 查询静态物料有效性分页
     */
    @Override
    public IPage<AvailabilityStaticMaterial> findAvailabilityStaticMaterialPage(IPageNumDTO iPageNumDTO, AvailabilitySearchDTO searchDTO) {
        List<AvailabilityStaticMaterial> list = this.findAvailabilityStaticMaterialList(searchDTO);
        Integer pageSize = iPageNumDTO.getPageSize() != -1 ? iPageNumDTO.getPageSize() : list.size();
        Integer pageNum = iPageNumDTO.getPageNum();
        List<AvailabilityStaticMaterial> pageList = ListUtil.page(pageNum-1, pageSize, list);
        IPage<AvailabilityStaticMaterial> iPage = new Page<>(pageList.size(), pageSize, list.size() );
        iPage.setRecords(pageList);
        return iPage;
    }

    /**
     * 获得控制台数据
     */
    @Override
    public ControlBoardVO getControlBoardData(String inputLineCode) {
        if(StrUtil.isBlank(inputLineCode)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "没有LineCode！");
        }
        //获得控制台中 生产状态
        LineMaterialStatusVO lineStatus = lineMaterialStatusService.findOneByLineCode(inputLineCode);
        if(lineStatus == null || StrUtil.isBlank(lineStatus.getLineCode())){
            LineMaterialStatusDO lineMaterialStatusDO = new LineMaterialStatusDO();
            lineMaterialStatusDO.setVersion(1);
            lineMaterialStatusDO.setLineCode(inputLineCode);
            lineMaterialStatusDO.setStatus(LineMaterialStatusConstant.PRODUCING_INACTIVE);
            lineMaterialStatusDO.setMaterial(null);
            lineMaterialStatusDO.setDataJsonID(null);
            lineMaterialStatusDO.setStartProduceTime(null);
            lineMaterialStatusDO.setStopCalculateTime(null);
            lineMaterialStatusDO.setQuantity(0);
            lineMaterialStatusDO.setCreateTime(new Date());
            lineMaterialStatusDO.setUpdateTime(new Date());
            lineMaterialStatusService.save(lineMaterialStatusDO);
            lineStatus = lineMaterialStatusService.findOneByLineCode(inputLineCode);
        }
        String lineCode = lineStatus.getLineCode();
        Date startProduceTime = lineStatus.getStartProduceTime();
        Integer status = lineStatus.getStatus();
        if( status == LineMaterialStatusConstant.PRODUCING_INACTIVE){
            return ControlBoardVO.builder()
                    .lineMaterialStatus(lineStatus)
                    .build();
        }
        //获得控制台中 节点产量数据
        ProductionQuantityVO productionQuantity = this.getProductionQuantity(lineCode,startProduceTime);
        //获得控制台中 有效物料看板信息缓存
        List<AvailabilityStaticMaterial> productionBOM = componentDatajsonService.getAvailabilityStaticMaterial(lineStatus.getDataJsonID());
        //获得控制台中 看板叫料
        List<CallKanbanVO> callKanBan = callKanbanService.getNoSuccessListByLineCode(lineCode);
        //获得控制台中 看板状态
        KanBanStatusVO kanBanStatus = this.getKanBanStatus(callKanBan);
        //获得控制台中 原材料消耗
        List<ComponentUseCountVO> componentUseCount = this.getComponentUseCount(lineCode, productionBOM);
        //获得控制台中 总成需求
        List<ProductionMaterialNeedVO> productionMaterialNeed = this.getProductionMaterialNeed(lineCode);

        return ControlBoardVO.builder()
                .lineMaterialStatus(lineStatus)
                .kanBanStatus(kanBanStatus)
                .productionQuantity(productionQuantity)
                .callKanBan(callKanBan)
                .componentUseCount(componentUseCount)
                .productionMaterialNeed(productionMaterialNeed)
                .productionBOM(productionBOM)
                .build();
    }


    /** 停止生产流程 **/
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean stopProduction(String lineCode) {
        Date stopTime = new Date();
        if(StrUtil.isBlank(lineCode)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "产线代码不能为空！");
        }
        LineMaterialStatusDO lineMaterialStatusDO = lineMaterialStatusService.getById(lineCode);
        if(lineMaterialStatusDO != null && lineMaterialStatusDO.getStatus().equals(LineMaterialStatusConstant.PRODUCING_ACTIVE)){
            /** 产量信息新增到《物料需求》 **/
            List<LineMaterialStatusDO> lineMaterialStatusDOs = new ArrayList<>();
            lineMaterialStatusDOs.add(lineMaterialStatusDO);
            this.addProductionMaterialNeed(lineMaterialStatusDOs);

            /** 新增 《产线总成换型记录日志》**/
            LineMaterialRecordDO lineMaterialRecordDO = LineMaterialRecordDO.builder()
                    .lineCode(lineMaterialStatusDO.getLineCode())
                    .material(lineMaterialStatusDO.getMaterial())
                    .dataJsonID(lineMaterialStatusDO.getDataJsonID())
                    .quantity(lineMaterialStatusDO.getQuantity())
                    .startTime(lineMaterialStatusDO.getStartProduceTime())
                    .stopTime(stopTime)
                    .createTime(new Date())
                    .updateTime(new Date())
                    .build();
            lineMaterialRecordService.save(lineMaterialRecordDO);

            /** 更新 状态、上次计数结束时间  **/
            lineMaterialStatusDO.setStatus(LineMaterialStatusConstant.PRODUCING_INACTIVE);
            lineMaterialStatusDO.setMaterial(null);
            lineMaterialStatusDO.setDataJsonID(null);
            lineMaterialStatusDO.setStartProduceTime(null);
            lineMaterialStatusDO.setStopCalculateTime(null);
            lineMaterialStatusDO.setQuantity(0);
            lineMaterialStatusDO.setUpdateTime(new Date());
            lineMaterialStatusService.updateById(lineMaterialStatusDO);
        }
        return true;
    }


    /** 开始生产流程 **/
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean startProduction(StartProductionDTO startProductionDTO) {
        Date startTime = new Date();
        String lineCode = startProductionDTO.getLineCode();
        String material = startProductionDTO.getMaterial();
        if(StrUtil.isBlank(lineCode)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "产线代码不能为空！");
        }
        if(StrUtil.isBlank(material)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "产品总成号码不能为空！");
        }
        /** 保存有效物料看板信息缓存 **/
        List<AvailabilityStaticMaterial> componentList = startProductionDTO.getComponentList();
        String jsonStr = JSONUtil.toJsonStr(componentList);
//        JSONArray objects =JSONUtil.parseArray(jsonStr);  // Json转List
//        List<ProductionBOMCallMaterialVO> list = JSONUtil.toList(objects, ProductionBOMCallMaterialVO.class);
        String dataJsonID = lineCode + "-" + material + "-" + DateUtil.format(new Date(), "yyyyMMddHHmmss");
        ComponentDatajsonDO dataJsonDO = ComponentDatajsonDO.builder()
                .id(dataJsonID)
                .dataJson(jsonStr)
                .createTime(new Date())
                .updateTime(new Date())
                .build();
        componentDatajsonService.save(dataJsonDO);


        /* 更新 产线总成生产状态 */
        LineMaterialStatusDO lineMaterialStatusDO = lineMaterialStatusService.getById(lineCode);
        if(lineMaterialStatusDO == null){
            lineMaterialStatusDO = new LineMaterialStatusDO();
            lineMaterialStatusDO.setVersion(1);
            lineMaterialStatusDO.setLineCode(lineCode);
            lineMaterialStatusDO.setCreateTime(startTime);
        }
        lineMaterialStatusDO.setStatus(LineMaterialStatusConstant.PRODUCING_ACTIVE);
        lineMaterialStatusDO.setMaterial(material);
        lineMaterialStatusDO.setDataJsonID(dataJsonDO.getId());
        lineMaterialStatusDO.setStartProduceTime(startTime);
        lineMaterialStatusDO.setStopCalculateTime(startTime);
        lineMaterialStatusDO.setQuantity(0);
        lineMaterialStatusDO.setUpdateTime(startTime);
        return lineMaterialStatusService.saveOrUpdate(lineMaterialStatusDO);
    }

    /**
     * 换型生产流程
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean changeProduction(StartProductionDTO startProductionDTO) {
        String lineCode = startProductionDTO.getLineCode();
        String material = startProductionDTO.getMaterial();
        if(StrUtil.isBlank(lineCode)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "产线代码不能为空！");
        }
        if(StrUtil.isBlank(material)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "产品总成号码不能为空！");
        }
        this.stopProduction(lineCode);
        this.startProduction(startProductionDTO);
        return true;
    }


    /**
     * 计算在生产中的产线的产量
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean calculateActiveLineCodeQuantity() {
        List<LineMaterialStatusDO> activeDOList = lineMaterialStatusService.list(Wrappers.<LineMaterialStatusDO>lambdaQuery()
                .eq(LineMaterialStatusDO::getStatus,LineMaterialStatusConstant.PRODUCING_ACTIVE));
        this.addProductionMaterialNeed(activeDOList);
        return lineMaterialStatusService.updateBatchById(activeDOList);
    }


    /**
     * 计算在生产中的产线的产量
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean calculateLineCodeQuantity(String lineCode) {
        if(StrUtil.isBlank(lineCode)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "产线代码不能为空！");
        }
        List<LineMaterialStatusDO> activeDOList = lineMaterialStatusService.list(Wrappers.<LineMaterialStatusDO>lambdaQuery()
                .eq(LineMaterialStatusDO::getLineCode,lineCode)
                .eq(LineMaterialStatusDO::getStatus,LineMaterialStatusConstant.PRODUCING_ACTIVE));
        this.addProductionMaterialNeed(activeDOList);
        return lineMaterialStatusService.updateBatchById(activeDOList);
    }

    /**
     * 大屏展示驾驶舱
     */
    @Override
    public CallMaterAnalysisVO getCallMaterAnalysis() {

        List<BasePvbInfoVO> basePvbInfoVOList = basePvbInfoService.findList(BasePvbInfoSearchDTO.builder().build());
        Map<String, List<BasePvbInfoVO>> mapPvbInfo= basePvbInfoVOList.stream().collect(Collectors.groupingBy(BasePvbInfoVO::getLineCode));


        CallMaterAnalysisVO resultVO = new CallMaterAnalysisVO();
        /** 物料看板类型数量 **/
        List<NameCountVO> kanBanTypeCount = new ArrayList<>();
        Long typeProgramCount = callKanbanService.getBaseMapper().selectCount(Wrappers.<CallKanbanDO>lambdaQuery()
                .eq(CallKanbanDO::getCallType, CallKanbanConstant.CALL_TYPE_PROGRAM));
        Long typeManualCount = callKanbanService.getBaseMapper().selectCount(Wrappers.<CallKanbanDO>lambdaQuery()
                .eq(CallKanbanDO::getCallType, CallKanbanConstant.CALL_TYPE_MANUAL));
        kanBanTypeCount.add(NameCountVO.builder().name("自动").value(typeProgramCount).build());
        kanBanTypeCount.add(NameCountVO.builder().name("手动").value(typeManualCount).build());
        resultVO.setKanBanTypeCount(kanBanTypeCount);
        /** 物料看板总数 **/
        Long kanBanTotal = callKanbanService.getBaseMapper().selectCount(Wrappers.<CallKanbanDO>lambdaQuery()
                .ne(CallKanbanDO::getState, CallKanbanConstant.CALL_TYPE_PROGRAM));
        resultVO.setKanBanTotal(kanBanTotal);
        /** 物料看板类型数量 **/
        List<NameCountVO> kanBanStatusCount = new ArrayList<>();
        Long statusWaitCount = callKanbanService.getBaseMapper().selectCount(Wrappers.<CallKanbanDO>lambdaQuery()
                .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_WAITING));
        // Long statusCallingCount = callKanbanService.getBaseMapper().selectCount(Wrappers.<CallKanbanDO>lambdaQuery()
        //         .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_CALLING));
        Long statusSucceedCount = callKanbanService.getBaseMapper().selectCount(Wrappers.<CallKanbanDO>lambdaQuery()
                .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_SUCCEED));
        Long statusFailedCount = callKanbanService.getBaseMapper().selectCount(Wrappers.<CallKanbanDO>lambdaQuery()
                .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_FAILED));
        Long statusCancelCount = callKanbanService.getBaseMapper().selectCount(Wrappers.<CallKanbanDO>lambdaQuery()
                .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_CANCEL));
        kanBanStatusCount.add(NameCountVO.builder().name("等待").value(statusWaitCount).build());
        kanBanStatusCount.add(NameCountVO.builder().name("成功").value(statusSucceedCount).build());
        kanBanStatusCount.add(NameCountVO.builder().name("失败").value(statusFailedCount).build());
        kanBanStatusCount.add(NameCountVO.builder().name("取消").value(statusCancelCount).build());
        resultVO.setKanBanStatusCount(kanBanStatusCount);
        /** 成功率 **/
        List<Double> successRate = new ArrayList<>();
        successRate.add(NumberUtil.mul(NumberUtil.div(statusSucceedCount, kanBanTotal, 4), 100).doubleValue());
        resultVO.setSuccessRate(successRate);
        /** 当天物料看板状态数量 **/
        List<NameCountVO> dayKanBanStatusCount = new ArrayList<>();
        Date beginOfDay = DateUtil.beginOfDay(new Date());
        Date endOfDay = DateUtil.endOfDay(new Date());
        Long dayStatusWaitCount = callKanbanService.getBaseMapper().selectCount(Wrappers.<CallKanbanDO>lambdaQuery()
                .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_WAITING)
                .between(CallKanbanDO::getCreateTime, beginOfDay, endOfDay));
        // Long dayStatusCallingCount = callKanbanService.getBaseMapper().selectCount(Wrappers.<CallKanbanDO>lambdaQuery()
        //         .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_CALLING)
        //         .between(CallKanbanDO::getCreateTime, beginOfDay, endOfDay));
        Long dayStatusSucceedCount = callKanbanService.getBaseMapper().selectCount(Wrappers.<CallKanbanDO>lambdaQuery()
                .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_SUCCEED)
                .between(CallKanbanDO::getCreateTime, beginOfDay, endOfDay));
        Long dayStatusFailedCount = callKanbanService.getBaseMapper().selectCount(Wrappers.<CallKanbanDO>lambdaQuery()
                .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_FAILED)
                .between(CallKanbanDO::getCreateTime, beginOfDay, endOfDay));
        Long dayStatusCancelCount = callKanbanService.getBaseMapper().selectCount(Wrappers.<CallKanbanDO>lambdaQuery()
                .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_CANCEL)
                .between(CallKanbanDO::getCreateTime, beginOfDay, endOfDay));
        dayKanBanStatusCount.add(NameCountVO.builder().name("等待").value(dayStatusWaitCount).build());
        dayKanBanStatusCount.add(NameCountVO.builder().name("成功").value(dayStatusSucceedCount).build());
        dayKanBanStatusCount.add(NameCountVO.builder().name("失败").value(dayStatusFailedCount).build());
        dayKanBanStatusCount.add(NameCountVO.builder().name("取消").value(dayStatusCancelCount).build());
        resultVO.setDayKanBanStatusCount(dayKanBanStatusCount);
        /** 在使用的产线数 **/
        Long lineUse = lineMaterialStatusService.getBaseMapper().selectCount(Wrappers.<LineMaterialStatusDO>lambdaQuery()
                .eq(LineMaterialStatusDO::getStatus, LineMaterialStatusConstant.PRODUCING_ACTIVE));
        resultVO.setLineUse(lineUse);
        /** 在使用的产线数 **/
        Long lineDisUse = lineMaterialStatusService.getBaseMapper().selectCount(Wrappers.<LineMaterialStatusDO>lambdaQuery()
                .eq(LineMaterialStatusDO::getStatus, LineMaterialStatusConstant.PRODUCING_INACTIVE));
        resultVO.setLineTotal(lineUse+lineDisUse);

        /** 表格数据 **/
        List<List<Object>> tableList = new ArrayList<>();
        List<LineMaterialStatusDO> list = lineMaterialStatusService.list();
        for (LineMaterialStatusDO tempDO : list){
            List<Object> lineObj = new ArrayList<>();
            //产线
            String lineCode = tempDO.getLineCode();
            lineObj.add(0, lineCode);
            //呼叫状态
            Integer status = tempDO.getStatus();
            lineObj.add(1, status == 1 ? "生成中" : "未生产");

            //当前生产
            String material = tempDO.getMaterial();
            lineObj.add(2, StrUtil.isBlank(material) ? "Na" : material);

            //当天生产总数
            Integer quantity = tempDO.getQuantity();
            List<LineMaterialRecordDO> lineRecordDOList = lineMaterialRecordService.getBaseMapper().selectList(Wrappers.<LineMaterialRecordDO>lambdaQuery()
                    .eq(LineMaterialRecordDO::getLineCode, lineCode)
                    .between(LineMaterialRecordDO::getStartTime, beginOfDay, endOfDay)
            );
            for (LineMaterialRecordDO lineRecordDO : lineRecordDOList){
                quantity = quantity + lineRecordDO.getQuantity();
            }
            lineObj.add(3, quantity);

            //当天物料看板数量
            Long lineKanBanSucceedCount = 0L;
            Long lineKanBanTotalCount = 0L;
            List<BasePvbInfoVO> pvbInfoVOList = mapPvbInfo.get(lineCode);
            for (BasePvbInfoVO pvbInfoVO : pvbInfoVOList){
                String pvbCode = pvbInfoVO.getPvbCode();
                lineKanBanTotalCount = lineKanBanTotalCount + callKanbanService.getBaseMapper().selectCount(Wrappers.<CallKanbanDO>lambdaQuery()
                        .eq(CallKanbanDO::getPvbCode, pvbCode)
                        .between(CallKanbanDO::getCreateTime, beginOfDay, endOfDay));
                lineKanBanSucceedCount = lineKanBanSucceedCount + callKanbanService.getBaseMapper().selectCount(Wrappers.<CallKanbanDO>lambdaQuery()
                        .eq(CallKanbanDO::getPvbCode, pvbCode)
                        .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_SUCCEED)
                        .between(CallKanbanDO::getCreateTime, beginOfDay, endOfDay));
            }
            lineObj.add(4, lineKanBanTotalCount);
            //成功率
            String lineSuccessRate = "";
            try {
                lineSuccessRate = ""+NumberUtil.mul(NumberUtil.div(lineKanBanSucceedCount, lineKanBanTotalCount, 4), 100).doubleValue()+"%";
            }catch (Exception e){
                lineSuccessRate = "Na";
            }
            lineObj.add(5, lineSuccessRate);
            tableList.add(lineObj);
        }
        resultVO.setTableList(tableList);
        return resultVO;
    }


    /**
     * 产量信息新增到《物料需求》
     */
    private void addProductionMaterialNeed(List<LineMaterialStatusDO> lineMaterialStatusDOList){
        List<LineStationDTO> lineStationDTOList = calculationConfig.getLineStationDTOList(); //需要从配置文件中获取
        // List<String> lineCodes = lineStationDTOList.stream().map(LineStationDTO::getLineCode).collect(Collectors.toList());
        Map<String, LineStationDTO> lineStationMap = lineStationDTOList.stream().collect(Collectors.toMap(LineStationDTO::getLineCode, m -> m, (k1, k2) -> k1));

        if (!CollectionUtils.isEmpty(lineMaterialStatusDOList)) {
            lineMaterialStatusDOList.forEach(lineMaterialStatusDO -> {
                LineStationDTO lineStationDTO = lineStationMap.getOrDefault(lineMaterialStatusDO.getLineCode(), null);
                if (lineStationDTO != null) {
                    Date queryStart = lineMaterialStatusDO.getStopCalculateTime();
                    Date queryEnd = new Date();
                    Integer quantity = this.getLineCodeQuantity(lineStationDTO,queryStart,queryEnd);
                    if(quantity != 0 ){
                        ProductionMaterialNeedDO productionMaterialNeedDO = ProductionMaterialNeedDO.builder()
                                .plant(calculationConfig.getPlantCode())
                                .lineCode(lineMaterialStatusDO.getLineCode())
                                .material(lineMaterialStatusDO.getMaterial())
                                .dataJsonID(lineMaterialStatusDO.getDataJsonID())
                                .type(ProductionMaterialNeedConstant.DATA_TYPE_PROGRAM)
                                .state(ProductionMaterialNeedConstant.DATA_STATUS_UNREAD)
                                .quantity(Double.valueOf(quantity))
                                .startTime(queryStart)
                                .endTime(queryEnd)
                                .createTime(new Date())
                                .updateTime(new Date())
                                .build();
                        productionMaterialNeedService.save(productionMaterialNeedDO);
                    }
                    Integer quantityTemp = lineMaterialStatusDO.getQuantity() + quantity;
                    lineMaterialStatusDO.setQuantity(quantityTemp);
                    lineMaterialStatusDO.setStopCalculateTime(queryEnd);
                    lineMaterialStatusDO.setUpdateTime(new Date());
                }
            });
        }
    }



    /** 获得产量信息 **/
    private Integer getLineCodeQuantity(LineStationDTO lineStationDTO, Date queryStart, Date queryEnd){
        Integer quantity = feignTraceabilityService.findStatIdxCount(
                lineStationDTO.getLine(),
                lineStationDTO.getStation(),
                lineStationDTO.getStatIdx(),
                DateUtil.format(queryStart, DatePattern.NORM_DATETIME_PATTERN),
                DateUtil.format(queryEnd, DatePattern.NORM_DATETIME_PATTERN));
        if(quantity == null){
            return 0;
        }
        return quantity;
    }




    @SuppressWarnings("unchecked")
    private Map<String,List<String>> getlineCodeMaterialList(){
        /** 获得整理后的生产bom中 <-material,component-> **/
        List<BomOutDataDO> allBomOutDataDO = bomOutDataMapper.selectList(Wrappers.<BomOutDataDO>lambdaQuery()
                .select(BomOutDataDO::getMaterial,BomOutDataDO::getComponent)
                .groupBy(BomOutDataDO::getMaterial)
                .groupBy(BomOutDataDO::getComponent)
                .orderByAsc(BomOutDataDO::getMaterial)
                .orderByAsc(BomOutDataDO::getComponent));
        Map<String, List<BomOutDataDO>> map_bomByComponent = allBomOutDataDO.stream().collect(Collectors.groupingBy(BomOutDataDO::getComponent));

        List<BasePvbInfoDO> basePvbInfoDOList = basePvbInfoMapper.selectList(Wrappers.<BasePvbInfoDO>lambdaQuery()
                .orderByAsc(BasePvbInfoDO::getLineCode));
        Set<String> pvbCodes = basePvbInfoDOList.stream().map(BasePvbInfoDO::getPvbCode).collect(toSet());
        Map<String, BasePvbInfoDO> map_pvbInfoByPvbCode = basePvbInfoDOList.stream().collect(Collectors.toMap(BasePvbInfoDO::getPvbCode, p -> p));

        /** 获得看板中 <-pvbCode,component-> **/
        List<BaseKanbanInfoDO> kanbanComponentList = baseKanbanInfoMapper.selectList(Wrappers.<BaseKanbanInfoDO>lambdaQuery()
                .select(BaseKanbanInfoDO::getPvbCode,BaseKanbanInfoDO::getComponent)
                .in(BaseKanbanInfoDO::getPvbCode,pvbCodes)
                .groupBy(BaseKanbanInfoDO::getPvbCode)
                .groupBy(BaseKanbanInfoDO::getComponent)
                .orderByAsc(BaseKanbanInfoDO::getPvbCode)
                .orderByAsc(BaseKanbanInfoDO::getComponent)
        );

        Set<String> keyString = new HashSet<>();
        kanbanComponentList.forEach(kanbanItem->{
            String pvbCode = kanbanItem.getPvbCode();
            String lineCode = map_pvbInfoByPvbCode.get(pvbCode).getLineCode();
            String component = kanbanItem.getComponent();
            List<BomOutDataDO> bomOutDataDOList = map_bomByComponent.get(component);
            if(!ObjectUtil.isEmpty(bomOutDataDOList)){
                for (BomOutDataDO item : bomOutDataDOList){
                    String material = item.getMaterial();
                    String key = lineCode+":"+material;
                    keyString.add(key);
                }
            }
        });

        Map<String,List<String>> out = new HashMap<>();
        keyString.forEach(key->{
            String[] keys = key.split(":");
            String lineCode = keys[0];
            String material = keys[1];
            List<String> materialList = out.get(lineCode);
            if(ObjectUtil.isEmpty(materialList)){
                List<String> newOne = new ArrayList<>();
                newOne.add(material);
                out.put(lineCode,newOne);
            }else{
                materialList.add(material);
                out.put(lineCode,materialList);
            }
        });
        return out;
        /*
        List<BomOutDataDO> tempList = new ArrayList<>();
        List<List<String>> componentLists = ListUtil.split(new ArrayList<>(componentSet),1000);
        for(List<String> Kanban_component : componentLists){
            List<BomOutDataDO> list = bomOutDataMapper.selectList(Wrappers.<BomOutDataDO>lambdaQuery()
                    .select(BomOutDataDO::getMaterial,BomOutDataDO::getComponent)
                    .in(BomOutDataDO::getComponent, Kanban_component)
                    .groupBy(BomOutDataDO::getMaterial)
                    .groupBy(BomOutDataDO::getComponent)
                    .orderByAsc(BomOutDataDO::getMaterial)
                    .orderByAsc(BomOutDataDO::getComponent));
            tempList.addAll(list);
        }
        tempList = tempList.stream()
                .sorted(Comparator.comparing(BomOutDataDO::getMaterial)
                        .thenComparing(BomOutDataDO::getComponent))
                .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                        new TreeSet<>(Comparator.comparing(o -> o.getMaterial() + ";" + o.getComponent() ))), ArrayList::new));
        */
    }

    /* 
    private Map<String,List<String>> getlineCodeMaterialListByRedis(){
        Map<String,List<String>> out = new HashMap<>();
        boolean isHas = redisUtils.hasKey(RedisKeyConstant.REDIS_ALL_LINE_MATERIAL_LIST_KEY);
        if(isHas){
            out = (Map<String,List<String>>) redisUtils.get(RedisKeyConstant.REDIS_ALL_LINE_MATERIAL_LIST_KEY);
        }else {
            out = this.getlineCodeMaterialList();
            redisUtils.set(RedisKeyConstant.REDIS_ALL_LINE_MATERIAL_LIST_KEY,out,expireSeconds);
        }
        return out;
    }
    */

    /**
     * 获得控制台中的节点产量数据
     */
    private ProductionQuantityVO getProductionQuantity(String lineCode, Date startProduceTime){
        Date queryStart = null;
        Date queryEnd = startProduceTime;
        String title = "";
        List<ProductionQuantityDataVO> data = new ArrayList<>();

        List<LineStationDTO> lineStationDTOList = calculationConfig.getLineStationDTOList(); //需要从配置文件中获取
        Map<String, LineStationDTO> lineStationMap = lineStationDTOList.stream().collect(Collectors.toMap(LineStationDTO::getLineCode, m -> m, (k1, k2) -> k1));
        LineStationDTO lineStationDTO = lineStationMap.getOrDefault(lineCode, null);
        if (lineStationDTO != null) {
            title = lineStationDTO.getLine()+"_"+lineStationDTO.getStation()+"_"+lineStationDTO.getStatIdx();
            do{
                if( queryStart == null ){
                    queryStart = startProduceTime;
                }else{
                    Date offsetTemp = DateUtil.offsetMinute(queryEnd,2);
                    queryStart = DateUtil.beginOfHour(offsetTemp);
                }
                queryEnd = DateUtil.endOfHour(queryStart);
                Integer quantity = this.getLineCodeQuantity(lineStationDTO,queryStart,queryEnd);
                String queryStartStr = DateUtil.formatDateTime(queryStart);
                String queryEndStr = DateUtil.formatDateTime(queryEnd);
                String hourNumber = DateUtil.format(queryStart, "HH");
                data.add(ProductionQuantityDataVO.builder()
                        .hourNumber(hourNumber)
                        .quantity(quantity)
                        .timeFrame(queryStartStr+" - "+queryEndStr)
                        .build());
            }while(new Date().after(queryEnd));
        }
        return ProductionQuantityVO.builder().title(title).data(data).build();
    }

    /**
     * 获得控制台中的看板状态
     */
    private KanBanStatusVO getKanBanStatus(List<CallKanbanVO> callKanBan) {
        Long lineRemainingKanban = callKanbanService.getNoSuccessCount();
        return KanBanStatusVO.builder().remainingKanban(Math.toIntExact(lineRemainingKanban)).lineRemainingKanban(callKanBan.size()).build();
    }

    /**
     * 获得控制台中的总成需求
     */
    private List<ProductionMaterialNeedVO> getProductionMaterialNeed(String lineCode) {
        List<ProductionMaterialNeedVO> list = productionMaterialNeedService.findList(ProductionMaterialNeedSearchDTO.builder()
                .lineCode(lineCode)
                .state(ProductionMaterialNeedConstant.DATA_STATUS_UNREAD)
                .build());
        list = list.stream().sorted(Comparator.comparing(ProductionMaterialNeedVO::getCreateTime)).collect(Collectors.toList());
        return list;
    }

    /**
     * 获得控制台中的原材料消耗
     */
    private List<ComponentUseCountVO> getComponentUseCount(String lineCode, List<AvailabilityStaticMaterial> productionBOM) {
        Map<String, List<AvailabilityStaticMaterial>> maps = productionBOM.stream()
                .collect(Collectors.groupingBy(AvailabilityStaticMaterial::getComponent));
        List<ComponentUseCountVO> list = componentUseCountService.findList(ComponentUseCountSearchDTO.builder()
                .lineCode(lineCode)
                .build());
        list = list.stream().filter(o->{
            List<AvailabilityStaticMaterial> l = maps.get(o.getComponent());
            return !ObjectUtil.isEmpty(l);
        }).sorted(Comparator.comparing(ComponentUseCountVO::getComponent)).collect(Collectors.toList());
        return list;
    }
}
