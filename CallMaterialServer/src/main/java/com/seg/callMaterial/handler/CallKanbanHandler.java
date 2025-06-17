package com.seg.callMaterial.handler;


import cn.hutool.core.bean.BeanUtil;
import com.seg.callMaterial.entity.CallKanbanDO;
import com.seg.callMaterial.model.dto.CallKanbanDTO;
import com.seg.callMaterial.model.vo.CallKanbanVO;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * CallKanbanHandler
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-03-19
 */
@Component
public class CallKanbanHandler {


    /**
     * CallKanbanDO --> CallKanbanVO
     **/
    public static CallKanbanVO copy2CallKanbanVO(CallKanbanDO source) {
        try {
            CallKanbanVO target = new CallKanbanVO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<CallKanbanVO> copyList2CallKanbanVO(List<CallKanbanDO> sources) {
        try {
            return BeanUtil.copyToList(sources, CallKanbanVO.class);
        } catch (Exception e) {
            return null;
        }
    }


    /**
     * CallKanbanDTO --> CallKanbanDO
     **/
    public static CallKanbanDO copy2CallKanbanDO(CallKanbanDTO source) {
        try {
            CallKanbanDO target = CallKanbanDO.builder().build();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<CallKanbanDO> copyList2CallKanbanDO(List<CallKanbanDTO> sources) {
        try {
            return BeanUtil.copyToList(sources, CallKanbanDO.class);
        } catch (Exception e) {
            return null;
        }
    }


}