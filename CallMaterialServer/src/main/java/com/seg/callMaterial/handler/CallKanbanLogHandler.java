package com.seg.callMaterial.handler;


import cn.hutool.core.bean.BeanUtil;
import com.seg.callMaterial.entity.CallKanbanLogDO;
import com.seg.callMaterial.model.dto.CallKanbanLogDTO;
import com.seg.callMaterial.model.vo.CallKanbanLogVO;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * CallKanbanLogHandler
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-03-19
 */
@Component
public class CallKanbanLogHandler {


    /**
     * CallKanbanLogDO --> CallKanbanLogVO
     **/
    public static CallKanbanLogVO copy2CallKanbanLogVO(CallKanbanLogDO source) {
        try {
            CallKanbanLogVO target = new CallKanbanLogVO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<CallKanbanLogVO> copyList2CallKanbanLogVO(List<CallKanbanLogDO> sources) {
        try {
            return BeanUtil.copyToList(sources, CallKanbanLogVO.class);
        } catch (Exception e) {
            return null;
        }
    }


    /**
     * CallKanbanLogDTO --> CallKanbanLogDO
     **/
    public static CallKanbanLogDO copy2CallKanbanLogDO(CallKanbanLogDTO source) {
        try {
            CallKanbanLogDO target = new CallKanbanLogDO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<CallKanbanLogDO> copyList2CallKanbanLogDO(List<CallKanbanLogDTO> sources) {
        try {
            return BeanUtil.copyToList(sources, CallKanbanLogDO.class);
        } catch (Exception e) {
            return null;
        }
    }


}