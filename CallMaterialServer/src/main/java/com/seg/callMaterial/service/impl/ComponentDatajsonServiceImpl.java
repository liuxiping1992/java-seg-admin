package com.seg.callMaterial.service.impl;

import cn.hutool.json.JSONUtil;
import com.seg.callMaterial.entity.ComponentDatajsonDO;
import com.seg.callMaterial.mapper.ComponentDatajsonMapper;
import com.seg.callMaterial.model.vo.AvailabilityStaticMaterial;
import com.seg.callMaterial.service.ComponentDatajsonService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.*;

/**
 * <p>
 * 有效物料看板信息缓存表 服务实现类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-03-07
 */
@Service
@DS("callMaterialServer")
public class ComponentDatajsonServiceImpl extends ServiceImpl<ComponentDatajsonMapper, ComponentDatajsonDO> implements ComponentDatajsonService {

    @Resource
    private ComponentDatajsonMapper componentDatajsonMapper;

    /**
    * 根据id 查询一个
    */
    @Override
    public ComponentDatajsonDO findByID(String id){
        return componentDatajsonMapper.selectOne(Wrappers.<ComponentDatajsonDO>lambdaQuery()
                .eq(ComponentDatajsonDO::getId, id));
    }


    /**
    * 根据ids，删除
    */
    @Override
    public boolean deleteByID(List<String> ids){
        return this.removeBatchByIds(ids);
    }

    @Override
    public List<AvailabilityStaticMaterial> getAvailabilityStaticMaterial(String id) {
        ComponentDatajsonDO componentDatajsonDO = this.baseMapper.selectOne(Wrappers.<ComponentDatajsonDO>lambdaQuery()
                .eq(ComponentDatajsonDO::getId, id));
        String dataJson = componentDatajsonDO.getDataJson();
        return JSONUtil.toList(dataJson, AvailabilityStaticMaterial.class);
    }


}


