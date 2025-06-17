package com.seg.sapRFC.serviceFormal;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.sapRFC.entity.SapFormalRfcLogDO;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.sapRFC.model.dto.SapRfcLogDTO;
import com.seg.sapRFC.model.dto.SapRfcLogSearchDTO;
import com.seg.sapRFC.model.vo.SapRfcLogVO;

import java.util.List;

/**
 * <p>
 * 操作日志 服务类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-08
 */
public interface SapFormalRfcLogService extends IService<SapFormalRfcLogDO> {

    /**
     * 查询一个
     */
    SapRfcLogVO findOne(SapRfcLogSearchDTO sapRfcLogSearchDTO);

    /**
     * 查询清单
     */
    List<SapRfcLogVO> findList(SapRfcLogSearchDTO sapRfcLogSearchDTO);

    /**
     * 查询分页
     */
    IPage<SapRfcLogVO> findPage(IPageNumDTO iPageNumDTO, SapRfcLogSearchDTO sapRfcLogSearchDTO);

    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<SapRfcLogDTO> sapRfcLogDTOList);

    /**
     * 根据ids，删除
     */
    boolean deleteByID(List<String> ids);

}
