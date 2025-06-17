package com.seg.callMaterial.handler;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.seg.callMaterial.entity.BomOutDataDO;
import com.seg.callMaterial.entity.FilterBomDataDO;
import com.seg.callMaterial.mapper.FilterBomDataMapper;
import com.seg.callMaterial.model.vo.BomOutDataVO;
import com.seg.callMaterial.model.dto.BomOutDataDTO;
import com.seg.callMaterial.model.vo.ProductionBOMCallMaterialVO;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toSet;

/**
 * <p>
 * BomOutDataHandler
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-24
 */
@Component
public class BomOutDataHandler {

    @Resource
    private FilterBomDataMapper filterBomDataMapper;

    /**
     * BomOutDataDO --> BomOutDataVO
     **/
    public static BomOutDataVO copy2BomOutDataVO(BomOutDataDO source) {
        try {
            BomOutDataVO target = new BomOutDataVO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<BomOutDataVO> copyList2BomOutDataVO(List<BomOutDataDO> sources) {
        try {
            return BeanUtil.copyToList(sources, BomOutDataVO.class);
        } catch (Exception e) {
            return null;
        }
    }


    /**
     * BomOutDataDTO --> BomOutDataDO
     **/
    public static BomOutDataDO copy2BomOutDataDO(BomOutDataDTO source) {
        try {
            BomOutDataDO target = new BomOutDataDO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<BomOutDataDO> copyList2BomOutDataDO(List<BomOutDataDTO> sources) {
        try {
            return BeanUtil.copyToList(sources, BomOutDataDO.class);
        } catch (Exception e) {
            return null;
        }
    }


    public List<ProductionBOMCallMaterialVO> copyList2ProductionBOMCallMaterialVO(List<BomOutDataDO> sources) {
        try {
            List<ProductionBOMCallMaterialVO> targetList = BeanUtil.copyToList(sources, ProductionBOMCallMaterialVO.class);
            addActiveInfo(targetList);
            return targetList;
        } catch (Exception e) {
            return null;
        }
    }

    private void addActiveInfo(List<ProductionBOMCallMaterialVO> voList) {
        Map<String, FilterBomDataDO> map_filterList = new HashMap<>();
        Set<String> materials = voList.stream().map(ProductionBOMCallMaterialVO::getMaterial).collect(toSet());     //产品总成号码
        Set<String> components = voList.stream().map(ProductionBOMCallMaterialVO::getComponent).collect(toSet());   //零件号码
        if (materials.size() > 0 || components.size() > 0) {
            List<FilterBomDataDO> filterList = filterBomDataMapper.selectList(Wrappers.<FilterBomDataDO>lambdaQuery()
                    .in(!ObjectUtil.isEmpty(materials), FilterBomDataDO::getMaterial, materials)
                    .in(!ObjectUtil.isEmpty(materials), FilterBomDataDO::getComponent, components)
                    .orderByAsc(FilterBomDataDO::getMaterial)
                    .orderByAsc(FilterBomDataDO::getComponent));
            map_filterList = filterList.stream().collect(Collectors.toMap(p-> p.getMaterial()+":"+p.getComponent(), p -> p));
        }
        Map<String, FilterBomDataDO> finalMap_filterList = map_filterList;
        voList.forEach(vo->{
            String key = vo.getMaterial()+":"+vo.getComponent();
            FilterBomDataDO filterBomDataDO = finalMap_filterList.get(key);
            if(filterBomDataDO != null){
                vo.setFilterId(filterBomDataDO.getId());
                vo.setActive(filterBomDataDO.getActive());
            }else{
                vo.setFilterId(null);
                vo.setActive(0);
            }
        });
    }
}