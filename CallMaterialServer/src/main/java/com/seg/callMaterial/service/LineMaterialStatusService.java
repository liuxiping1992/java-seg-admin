package com.seg.callMaterial.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.entity.LineMaterialStatusDO;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.callMaterial.model.vo.LineMaterialStatusVO;
import com.seg.callMaterial.model.dto.LineMaterialStatusDTO;
import com.seg.callMaterial.model.dto.LineMaterialStatusSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;

import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

/**
 * <p>
 * 产线总成生产状态 服务类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-03-07
 */
public interface LineMaterialStatusService extends IService<LineMaterialStatusDO> {

    /**
     * 查询一个
     */
    LineMaterialStatusVO findOne(LineMaterialStatusSearchDTO lineMaterialStatusSearchDTO);

    /**
     * 查询一个
     */
    LineMaterialStatusVO findOneByLineCode(String lineCode);

    /**
     * 查询清单
     */
    List<LineMaterialStatusVO> findList(LineMaterialStatusSearchDTO lineMaterialStatusSearchDTO);

    /**
     * 查询分页
     */
    IPage<LineMaterialStatusVO> findPage(IPageNumDTO iPageNumDTO, LineMaterialStatusSearchDTO lineMaterialStatusSearchDTO);

    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<LineMaterialStatusDTO> lineMaterialStatusDTOList);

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
