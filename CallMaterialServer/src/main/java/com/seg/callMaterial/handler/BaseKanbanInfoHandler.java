package com.seg.callMaterial.handler;


import cn.hutool.core.bean.BeanUtil;
import com.seg.callMaterial.entity.BaseKanbanInfoDO;
import com.seg.callMaterial.model.dto.BaseKanbanInfoDTO;
import com.seg.callMaterial.model.vo.BaseKanbanInfoVO;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * BaseKanbanInfoHandler
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-01-25
 */
@Component
public class BaseKanbanInfoHandler {


    /**
     * BaseKanbanInfoDO --> BaseKanbanInfoVO
     **/
    public static BaseKanbanInfoVO copy2BaseKanbanInfoVO(BaseKanbanInfoDO source) {
        try {
            BaseKanbanInfoVO target = new BaseKanbanInfoVO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<BaseKanbanInfoVO> copyList2BaseKanbanInfoVO(List<BaseKanbanInfoDO> sources) {
        try {
            return BeanUtil.copyToList(sources, BaseKanbanInfoVO.class);
        } catch (Exception e) {
            return null;
        }
    }


    /**
     * BaseKanbanInfoDTO --> BaseKanbanInfoDO
     **/
    public static BaseKanbanInfoDO copy2BaseKanbanInfoDO(BaseKanbanInfoDTO source) {
        try {
            BaseKanbanInfoDO target = new BaseKanbanInfoDO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<BaseKanbanInfoDO> copyList2BaseKanbanInfoDO(List<BaseKanbanInfoDTO> sources) {
        try {
            return BeanUtil.copyToList(sources, BaseKanbanInfoDO.class);
        } catch (Exception e) {
            return null;
        }
    }


}