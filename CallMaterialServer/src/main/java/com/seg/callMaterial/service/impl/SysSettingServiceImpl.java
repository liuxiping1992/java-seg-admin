package com.seg.callMaterial.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.callMaterial.entity.SysSettingDO;
import com.seg.callMaterial.mapper.SysSettingMapper;
import com.seg.callMaterial.service.SysSettingService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-22
 */
@Service
@DS("callMaterialServer")
public class SysSettingServiceImpl extends ServiceImpl<SysSettingMapper, SysSettingDO> implements SysSettingService {


    @Override
    public SysSettingDO findOneById(String id) {
        if(StrUtil.isBlank(id)){
            return null;
        }
        return this.baseMapper.selectOne(Wrappers.<SysSettingDO>lambdaQuery()
                .eq(SysSettingDO::getId, id));
    }

    @Override
    public List<SysSettingDO> findListByIds(List<String> ids) {
        if(ObjectUtil.isEmpty(ids)){
            return new ArrayList<>();
        }
        return this.baseMapper.selectList(Wrappers.<SysSettingDO>lambdaQuery()
                .in(SysSettingDO::getId, ids));
    }

    @Override
    public boolean saveOrUpdateList(List<SysSettingDO> sysSetingDOList) {
        return this.saveOrUpdateBatch(sysSetingDOList);
    }



    @Override
    public boolean getRunSAPCallKanBan() {
        SysSettingDO settingDO = this.findOneById("RunSAPCallKanBan");
        if(settingDO == null){
            SysSettingDO sysSettingDO = new SysSettingDO();
            sysSettingDO.setId("RunSAPCallKanBan");
            sysSettingDO.setKeyName("RunSAPCallKanBan");
            sysSettingDO.setKeyValue("false");
            this.saveOrUpdate(sysSettingDO);
            return false;
        }
        try {
            return settingDO.getKeyValue().equals("true");
        }catch (Exception e){
            return false;
        }
    }



    @Override
    public void setRunSAPCallKanBan(boolean isRun) {
        SysSettingDO settingDO = this.findOneById("RunSAPCallKanBan");
        if(settingDO == null){
            settingDO = new SysSettingDO();
            settingDO.setId("RunSAPCallKanBan");
            settingDO.setKeyName("RunSAPCallKanBan");
            settingDO.setKeyValue("false");

        }
        if(isRun){
            settingDO.setKeyValue("true");
        }else{
            settingDO.setKeyValue("false");
        }
        this.saveOrUpdate(settingDO);
    }




}


