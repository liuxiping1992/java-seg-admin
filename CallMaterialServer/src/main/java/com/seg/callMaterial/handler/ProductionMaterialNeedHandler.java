package com.seg.callMaterial.handler;


import cn.hutool.core.bean.BeanUtil;
import com.seg.callMaterial.entity.ProductionMaterialNeedDO;
import com.seg.callMaterial.model.dto.ProductionMaterialNeedDTO;
import com.seg.callMaterial.model.vo.ProductionMaterialNeedVO;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * ProductionMaterialNeedHandler
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-02-27
 */
@Component
public class ProductionMaterialNeedHandler {


    /**
     * ProductionMaterialNeedDO --> ProductionMaterialNeedVO
     **/
    public static ProductionMaterialNeedVO copy2ProductionMaterialNeedVO(ProductionMaterialNeedDO source) {
        try {
            ProductionMaterialNeedVO target = new ProductionMaterialNeedVO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<ProductionMaterialNeedVO> copyList2ProductionMaterialNeedVO(List<ProductionMaterialNeedDO> sources) {
        try {
            return BeanUtil.copyToList(sources, ProductionMaterialNeedVO.class);
        } catch (Exception e) {
            return null;
        }
    }


    /**
     * ProductionMaterialNeedDTO --> ProductionMaterialNeedDO
     **/
    public static ProductionMaterialNeedDO copy2ProductionMaterialNeedDO(ProductionMaterialNeedDTO source) {
        try {
            ProductionMaterialNeedDO target = new ProductionMaterialNeedDO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<ProductionMaterialNeedDO> copyList2ProductionMaterialNeedDO(List<ProductionMaterialNeedDTO> sources) {
        try {
            return BeanUtil.copyToList(sources, ProductionMaterialNeedDO.class);
        } catch (Exception e) {
            return null;
        }
    }


}