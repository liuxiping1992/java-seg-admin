package com.seg.callMaterial.handler;


import cn.hutool.core.bean.BeanUtil;
import com.seg.callMaterial.entity.MaterialUserDO;
import com.seg.callMaterial.model.dto.MaterialUserDTO;
import com.seg.callMaterial.model.vo.MaterialUserVO;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * MaterialUserHandler
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-04-10
 */
@Component
public class MaterialUserHandler {


    /**
     * MaterialUserDO --> MaterialUserVO
     **/
    public static MaterialUserVO copy2MaterialUserVO(MaterialUserDO source) {
        try {
            MaterialUserVO target = new MaterialUserVO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<MaterialUserVO> copyList2MaterialUserVO(List<MaterialUserDO> sources) {
        try {
            return BeanUtil.copyToList(sources, MaterialUserVO.class);
        } catch (Exception e) {
            return null;
        }
    }


    /**
     * MaterialUserDTO --> MaterialUserDO
     **/
    public static MaterialUserDO copy2MaterialUserDO(MaterialUserDTO source) {
        try {
            MaterialUserDO target = new MaterialUserDO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<MaterialUserDO> copyList2MaterialUserDO(List<MaterialUserDTO> sources) {
        try {
            return BeanUtil.copyToList(sources, MaterialUserDO.class);
        } catch (Exception e) {
            return null;
        }
    }


}