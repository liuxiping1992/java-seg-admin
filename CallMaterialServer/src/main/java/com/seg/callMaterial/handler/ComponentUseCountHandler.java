package com.seg.callMaterial.handler;


import cn.hutool.core.bean.BeanUtil;
import com.seg.callMaterial.entity.ComponentUseCountDO;
import com.seg.callMaterial.model.dto.ComponentUseCountDTO;
import com.seg.callMaterial.model.vo.ComponentUseCountVO;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * ComponentUseCountHandler
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-02-27
 */
@Component
public class ComponentUseCountHandler {


    /**
     * ComponentUseCountDO --> ComponentUseCountVO
     **/
    public static ComponentUseCountVO copy2ComponentUseCountVO(ComponentUseCountDO source) {
        try {
            ComponentUseCountVO target = new ComponentUseCountVO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<ComponentUseCountVO> copyList2ComponentUseCountVO(List<ComponentUseCountDO> sources) {
        try {
            return BeanUtil.copyToList(sources, ComponentUseCountVO.class);
        } catch (Exception e) {
            return null;
        }
    }


    /**
     * ComponentUseCountDTO --> ComponentUseCountDO
     **/
    public static ComponentUseCountDO copy2ComponentUseCountDO(ComponentUseCountDTO source) {
        try {
            ComponentUseCountDO target = ComponentUseCountDO.builder().build();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<ComponentUseCountDO> copyList2ComponentUseCountDO(List<ComponentUseCountDTO> sources) {
        try {
            return BeanUtil.copyToList(sources, ComponentUseCountDO.class);
        } catch (Exception e) {
            return null;
        }
    }


}