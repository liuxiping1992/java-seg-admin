package com.seg.callMaterial.handler;


import cn.hutool.core.bean.BeanUtil;
import com.seg.callMaterial.entity.PvbStocksDO;
import com.seg.callMaterial.model.vo.PvbStocksVO;
import com.seg.callMaterial.model.dto.PvbStocksDTO;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * PvbStocksHandler
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-25
 */
@Component
public class PvbStocksHandler {


    /**
     * PvbStocksDO --> PvbStocksVO
     **/
    public static PvbStocksVO copy2PvbStocksVO(PvbStocksDO source) {
        try {
            PvbStocksVO target = new PvbStocksVO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<PvbStocksVO> copyList2PvbStocksVO(List<PvbStocksDO> sources) {
        try {
            return BeanUtil.copyToList(sources, PvbStocksVO.class);
        } catch (Exception e) {
            return null;
        }
    }


    /**
     * PvbStocksDTO --> PvbStocksDO
     **/
    public static PvbStocksDO copy2PvbStocksDO(PvbStocksDTO source) {
        try {
            PvbStocksDO target = new PvbStocksDO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    public static List<PvbStocksDO> copyList2PvbStocksDO(List<PvbStocksDTO> sources) {
        try {
            return BeanUtil.copyToList(sources, PvbStocksDO.class);
        } catch (Exception e) {
            return null;
        }
    }


}