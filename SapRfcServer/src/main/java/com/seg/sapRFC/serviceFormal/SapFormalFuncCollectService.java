package com.seg.sapRFC.serviceFormal;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.sapRFC.entity.SapFormalFuncCollectDO;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.sapRFC.model.dto.SapFuncCollectDTO;
import com.seg.sapRFC.model.dto.SapFuncCollectSearchDTO;
import com.seg.sapRFC.model.vo.SapFuncCollectVO;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-09
 */
public interface SapFormalFuncCollectService extends IService<SapFormalFuncCollectDO> {

    /**
     * 查询一个
     */
    SapFuncCollectVO findOne(SapFuncCollectSearchDTO sapFuncCollectSearchDTO);

    /**
     * 查询清单
     */
    List<SapFuncCollectVO> findList(SapFuncCollectSearchDTO sapFuncCollectSearchDTO);

    /**
     * 查询分页
     */
    IPage<SapFuncCollectVO> findPage(IPageNumDTO iPageNumDTO, SapFuncCollectSearchDTO sapFuncCollectSearchDTO);

    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<SapFuncCollectDTO> sapFuncCollectDTOList);

    /**
    * 根据ids，删除
    */
    boolean deleteByID(List<String> ids);

}
