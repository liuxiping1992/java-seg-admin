package com.seg.sapRFC.serviceFormal;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.sapRFC.entity.SapFormalFuncSearchDO;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.sapRFC.model.dto.SapFuncSearchDTO;
import com.seg.sapRFC.model.dto.SapFuncSearchSearchDTO;
import com.seg.sapRFC.model.vo.SapFuncSearchVO;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-09
 */
public interface SapFormalFuncSearchService extends IService<SapFormalFuncSearchDO> {

    /**
     * 查询一个
     */
    SapFuncSearchVO findOne(SapFuncSearchSearchDTO sapFuncSearchSearchDTO);

    /**
     * 查询清单
     */
    List<SapFuncSearchVO> findList(SapFuncSearchSearchDTO sapFuncSearchSearchDTO);

    /**
     * 查询分页
     */
    IPage<SapFuncSearchVO> findPage(IPageNumDTO iPageNumDTO, SapFuncSearchSearchDTO sapFuncSearchSearchDTO);

    /**
     * 同步数据
     */
    boolean syncData(List<SapFormalFuncSearchDO> sapFormalFuncSearchDOList);

    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<SapFuncSearchDTO> sapFuncSearchDTOList);


    boolean deleteAll();

    /**
     * 根据ids，删除
     */
    boolean deleteByID(List<String> ids);

    /** 获取方法的出入参 **/
    JSONObject getFunctionInOut(String functionName);
}
