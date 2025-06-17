package com.seg.callMaterial.handler;


import cn.hutool.core.bean.BeanUtil;
import com.seg.callMaterial.entity.LineMaterialRecordDO;
import com.seg.callMaterial.model.dto.LineMaterialRecordDTO;
import com.seg.callMaterial.model.vo.LineMaterialRecordVO;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * LineMaterialRecordHandler
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-02-28
 */
@Component
public class LineMaterialRecordHandler {


    /**
     * LineMaterialRecordDO --> LineMaterialRecordVO
     **/
    public static LineMaterialRecordVO copy2LineMaterialRecordVO(LineMaterialRecordDO source) {
        try {
            LineMaterialRecordVO target = new LineMaterialRecordVO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<LineMaterialRecordVO> copyList2LineMaterialRecordVO(List<LineMaterialRecordDO> sources) {
        try {
            return BeanUtil.copyToList(sources, LineMaterialRecordVO.class);
        } catch (Exception e) {
            return null;
        }
    }


    /**
     * LineMaterialRecordDTO --> LineMaterialRecordDO
     **/
    public static LineMaterialRecordDO copy2LineMaterialRecordDO(LineMaterialRecordDTO source) {
        try {
            LineMaterialRecordDO target = new LineMaterialRecordDO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<LineMaterialRecordDO> copyList2LineMaterialRecordDO(List<LineMaterialRecordDTO> sources) {
        try {
            return BeanUtil.copyToList(sources, LineMaterialRecordDO.class);
        } catch (Exception e) {
            return null;
        }
    }


}