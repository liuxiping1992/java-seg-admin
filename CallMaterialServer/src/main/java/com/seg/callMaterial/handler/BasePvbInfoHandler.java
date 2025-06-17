package com.seg.callMaterial.handler;


import cn.hutool.core.bean.BeanUtil;
import com.seg.callMaterial.entity.BasePvbInfoDO;
import com.seg.callMaterial.model.vo.BasePvbInfoVO;
import com.seg.callMaterial.model.dto.BasePvbInfoDTO;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * BasePvbInfoHandler
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-25
 */
@Component
public class BasePvbInfoHandler {


    /**
     * BasePvbInfoDO --> BasePvbInfoVO
     **/
    public static BasePvbInfoVO copy2BasePvbInfoVO(BasePvbInfoDO source) {
        try {
            BasePvbInfoVO target = new BasePvbInfoVO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<BasePvbInfoVO> copyList2BasePvbInfoVO(List<BasePvbInfoDO> sources) {
        try {
            return BeanUtil.copyToList(sources, BasePvbInfoVO.class);
        } catch (Exception e) {
            return null;
        }
    }


    /**
     * BasePvbInfoDTO --> BasePvbInfoDO
     **/
    public static BasePvbInfoDO copy2BasePvbInfoDO(BasePvbInfoDTO source) {
        try {
            BasePvbInfoDO target = new BasePvbInfoDO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<BasePvbInfoDO> copyList2BasePvbInfoDO(List<BasePvbInfoDTO> sources) {
        try {
            return BeanUtil.copyToList(sources, BasePvbInfoDO.class);
        } catch (Exception e) {
            return null;
        }
    }


}