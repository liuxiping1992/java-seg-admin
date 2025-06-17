package com.seg.callMaterial.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.model.dto.AvailabilitySearchDTO;
import com.seg.callMaterial.model.dto.BomOutDataSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.callMaterial.model.dto.StartProductionDTO;
import com.seg.callMaterial.model.vo.*;

import java.util.List;


public interface GeneralManageService {


    /**
     * 获得所有产线和总成的ValueLable
     */
    List<ValueLablelVO> getLineCodeMaterialLableVO();

    /**
     * 从Redis获得所有产线和总成的ValueLable
     */
    List<ValueLablelVO> getLineCodeMaterialLableVOByRedis();

    /**
     * 查询生产BOM叫料清单
     */
    List<ProductionBOMCallMaterialVO> findProductionBOMCallMaterialList(BomOutDataSearchDTO bomOutDataSearchDTO);

    /**
     * 查询生产BOM叫料分页
     */
    IPage<ProductionBOMCallMaterialVO> findProductionBOMCallMaterialPage(IPageNumDTO iPageNumDTO, BomOutDataSearchDTO bomOutDataSearchDTO);

    /**
     * 查询静态物料有效性清单
     */
    List<AvailabilityStaticMaterial> findAvailabilityStaticMaterialList(AvailabilitySearchDTO searchDTO);

    /**
     * 查询静态物料有效性分页
     */
    IPage<AvailabilityStaticMaterial> findAvailabilityStaticMaterialPage(IPageNumDTO iPageNumDTO, AvailabilitySearchDTO searchDTO);

    /**
     * 获得控制台数据
     */
    ControlBoardVO getControlBoardData(String lineCode);

    /**
     * 停止生产流程
     */
    Boolean stopProduction(String lineCode);

    /**
     * 开始生产流程
     */
    Boolean startProduction(StartProductionDTO startProductionDTO);

    /**
     * 换型生产流程
     */
    Boolean changeProduction(StartProductionDTO startProductionDTO);

    /**
     * 计算在生产中的产线的产量
     */
    Boolean calculateActiveLineCodeQuantity();

    /**
     * 计算在指定产线的产量
     */
    Boolean calculateLineCodeQuantity(String lineCode);


    /**
     * 大屏展示驾驶舱
     */
    CallMaterAnalysisVO getCallMaterAnalysis();
}
