package com.seg.callMaterial.handler;


import cn.hutool.core.bean.BeanUtil;
import com.seg.callMaterial.entity.LineMaterialStatusDO;
import com.seg.callMaterial.model.vo.LineMaterialStatusVO;
import com.seg.callMaterial.model.dto.LineMaterialStatusDTO;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * LineMaterialStatusHandler
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-03-07
 */
@Component
public class LineMaterialStatusHandler {


    /**
     * LineMaterialStatusDO --> LineMaterialStatusVO
     **/
    public static LineMaterialStatusVO copy2LineMaterialStatusVO(LineMaterialStatusDO source) {
        try {
            LineMaterialStatusVO target = new LineMaterialStatusVO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<LineMaterialStatusVO> copyList2LineMaterialStatusVO(List<LineMaterialStatusDO> sources) {
        try {
            return BeanUtil.copyToList(sources, LineMaterialStatusVO.class);
        } catch (Exception e) {
            return null;
        }
    }


    /**
     * LineMaterialStatusDTO --> LineMaterialStatusDO
     **/
    public static LineMaterialStatusDO copy2LineMaterialStatusDO(LineMaterialStatusDTO source) {
        try {
            LineMaterialStatusDO target = new LineMaterialStatusDO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<LineMaterialStatusDO> copyList2LineMaterialStatusDO(List<LineMaterialStatusDTO> sources) {
        try {
            return BeanUtil.copyToList(sources, LineMaterialStatusDO.class);
        } catch (Exception e) {
            return null;
        }
    }


}