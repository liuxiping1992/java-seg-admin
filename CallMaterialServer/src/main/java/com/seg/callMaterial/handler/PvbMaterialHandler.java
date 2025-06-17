package com.seg.callMaterial.handler;


import cn.hutool.core.bean.BeanUtil;
import com.seg.callMaterial.entity.PvbMaterialDO;
import com.seg.callMaterial.model.vo.PvbMaterialVO;
import com.seg.callMaterial.model.dto.PvbMaterialDTO;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * PvbMaterialHandler
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-03-22
 */
@Component
public class PvbMaterialHandler {


    /**
     * PvbMaterialDO --> PvbMaterialVO
     **/
    public static PvbMaterialVO copy2PvbMaterialVO(PvbMaterialDO source) {
        try {
            PvbMaterialVO target = new PvbMaterialVO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<PvbMaterialVO> copyList2PvbMaterialVO(List<PvbMaterialDO> sources) {
        try {
            return BeanUtil.copyToList(sources, PvbMaterialVO.class);
        } catch (Exception e) {
            return null;
        }
    }


    /**
     * PvbMaterialDTO --> PvbMaterialDO
     **/
    public static PvbMaterialDO copy2PvbMaterialDO(PvbMaterialDTO source) {
        try {
            PvbMaterialDO target = new PvbMaterialDO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<PvbMaterialDO> copyList2PvbMaterialDO(List<PvbMaterialDTO> sources) {
        try {
            return BeanUtil.copyToList(sources, PvbMaterialDO.class);
        } catch (Exception e) {
            return null;
        }
    }


}