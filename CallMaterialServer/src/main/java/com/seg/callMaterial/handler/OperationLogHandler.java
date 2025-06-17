package com.seg.callMaterial.handler;


import cn.hutool.core.bean.BeanUtil;
import com.seg.callMaterial.entity.OperationLogDO;
import com.seg.callMaterial.model.vo.OperationLogVO;
import com.seg.callMaterial.model.dto.OperationLogDTO;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * OperationLogHandler
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-23
 */
@Component
public class OperationLogHandler{


    /** OperationLogDO --> OperationLogVO **/
    public static OperationLogVO copy2OperationLogVO(OperationLogDO source) {
        try {
            OperationLogVO target = new OperationLogVO();
            BeanUtil.copyProperties(source, target);
            return target;
        }catch (Exception e){
            return null;
        }
    }
    public static List<OperationLogVO> copyList2OperationLogVO(List<OperationLogDO> sources){
        try {
            return BeanUtil.copyToList(sources, OperationLogVO.class);
        }catch (Exception e){
            return null;
        }
    }




    /** OperationLogDTO --> OperationLogDO **/
    public static OperationLogDO copy2OperationLogDO(OperationLogDTO source) {
        try {
                OperationLogDO target = new OperationLogDO();
            BeanUtil.copyProperties(source, target);
            return target;
        }catch (Exception e){
            return null;
        }
    }
    public static List<OperationLogDO> copyList2OperationLogDO(List<OperationLogDTO> sources){
        try {
            return BeanUtil.copyToList(sources, OperationLogDO.class);
        }catch (Exception e){
            return null;
        }
    }


}