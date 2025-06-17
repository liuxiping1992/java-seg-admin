package com.seg.callMaterial.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.entity.CallKanbanLogDO;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.callMaterial.model.vo.CallKanbanLogVO;
import com.seg.callMaterial.model.dto.CallKanbanLogDTO;
import com.seg.callMaterial.model.dto.CallKanbanLogSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;

import org.springframework.web.multipart.MultipartFile;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

/**
 * <p>
 * 看板叫料日志 服务类
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-03-19
 */
public interface CallKanbanLogService extends IService<CallKanbanLogDO> {

    /**
     * 查询一个
     */
    CallKanbanLogVO findOne(CallKanbanLogSearchDTO callKanbanLogSearchDTO);

    /**
     * 查询清单
     */
    List<CallKanbanLogVO> findList(CallKanbanLogSearchDTO callKanbanLogSearchDTO);

    /**
     * 查询分页
     */
    IPage<CallKanbanLogVO> findPage(IPageNumDTO iPageNumDTO, CallKanbanLogSearchDTO callKanbanLogSearchDTO);

    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<CallKanbanLogDTO> callKanbanLogDTOList);

    /**
    * 根据ids，删除
    */
    boolean deleteByID(List<String> ids);

    /**
    * Excel导入,mode:insert(新增),covering(覆盖)
    */
    boolean importExcel(MultipartFile file, String mode) throws IOException;

    /**
    * Excel导出
    */
    void exportExcel(HttpServletResponse response) throws Exception;

}
