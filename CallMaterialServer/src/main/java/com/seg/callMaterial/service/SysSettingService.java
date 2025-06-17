package com.seg.callMaterial.service;

import com.seg.callMaterial.entity.SysSettingDO;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-22
 */
public interface SysSettingService extends IService<SysSettingDO> {

    /**
     * 查询一个
     */
    SysSettingDO findOneById(String id);

    /**
     * 查询清单
     */
    List<SysSettingDO> findListByIds(List<String> ids);


    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<SysSettingDO> sysSettingDOList);


    boolean getRunSAPCallKanBan();

    void setRunSAPCallKanBan(boolean isRun);
}
