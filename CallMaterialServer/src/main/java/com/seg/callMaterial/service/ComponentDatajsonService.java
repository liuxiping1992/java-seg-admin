package com.seg.callMaterial.service;

import com.seg.callMaterial.entity.ComponentDatajsonDO;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.callMaterial.model.vo.AvailabilityStaticMaterial;

import java.util.*;

/**
 * <p>
 * 有效物料看板信息缓存表 服务类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-03-07
 */
public interface ComponentDatajsonService extends IService<ComponentDatajsonDO> {

    /**
     * 根据id 查询一个
     */
    ComponentDatajsonDO findByID(String id);

    /**
    * 根据ids，删除
    */
    boolean deleteByID(List<String> ids);

    List<AvailabilityStaticMaterial> getAvailabilityStaticMaterial(String id);
}
