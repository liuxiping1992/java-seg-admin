package com.seg.callMaterial.handler;


import cn.hutool.core.bean.BeanUtil;
import com.seg.callMaterial.entity.FilterBomDataDO;
import com.seg.callMaterial.model.vo.FilterBomDataVO;
import com.seg.callMaterial.model.dto.FilterBomDataDTO;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * FilterBomDataHandler
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-24
 */
@Component
public class FilterBomDataHandler {


    /**
     * FilterBomDataDO --> FilterBomDataVO
     **/
    public static FilterBomDataVO copy2FilterBomDataVO(FilterBomDataDO source) {
        try {
            FilterBomDataVO target = new FilterBomDataVO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<FilterBomDataVO> copyList2FilterBomDataVO(List<FilterBomDataDO> sources) {
        try {
            return BeanUtil.copyToList(sources, FilterBomDataVO.class);
        } catch (Exception e) {
            return null;
        }
    }


    /**
     * FilterBomDataDTO --> FilterBomDataDO
     **/
    public static FilterBomDataDO copy2FilterBomDataDO(FilterBomDataDTO source) {
        try {
            FilterBomDataDO target = new FilterBomDataDO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<FilterBomDataDO> copyList2FilterBomDataDO(List<FilterBomDataDTO> sources) {
        try {
            return BeanUtil.copyToList(sources, FilterBomDataDO.class);
        } catch (Exception e) {
            return null;
        }
    }


}