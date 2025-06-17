package com.seg.callMaterial.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.entity.OperationLogDO;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.callMaterial.model.vo.OperationLogVO;
import com.seg.callMaterial.model.dto.OperationLogDTO;
import com.seg.callMaterial.model.dto.OperationLogSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;

import org.springframework.web.multipart.MultipartFile;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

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

    /**
    * Excel导入,mode:insert(新增),covering(覆盖)
    */
    boolean importExcel(MultipartFile file, String mode) throws IOException;

    /**
    * Excel导出
    */
    void exportExcel(HttpServletResponse response) throws Exception;

}
