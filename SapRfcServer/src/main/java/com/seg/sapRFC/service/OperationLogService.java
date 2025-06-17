package com.seg.sapRFC.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.sapRFC.entity.OperationLogDO;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.sapRFC.model.dto.OperationLogDTO;
import com.seg.sapRFC.model.dto.OperationLogSearchDTO;
import com.seg.sapRFC.model.vo.OperationLogVO;

import java.util.List;

/**
 * <p>
 * 操作日志 服务类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-23
 */
public interface OperationLogService extends IService<OperationLogDO> {

    /**
     * 查询一个
     */
    OperationLogVO findOne(OperationLogSearchDTO operationLogSearchDTO);

    /**
     * 查询清单
     */
    List<OperationLogVO> findList(OperationLogSearchDTO operationLogSearchDTO);

    /**
     * 查询分页
     */
    IPage<OperationLogVO> findPage(IPageNumDTO iPageNumDTO, OperationLogSearchDTO operationLogSearchDTO);

    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<OperationLogDTO> operationLogDTOList);

    /**
    * 根据ids，删除
    */
    boolean deleteByID(List<String> ids);
}
