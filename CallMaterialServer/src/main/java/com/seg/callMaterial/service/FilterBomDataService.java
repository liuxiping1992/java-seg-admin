package com.seg.callMaterial.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.entity.FilterBomDataDO;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.callMaterial.model.vo.FilterBomDataVO;
import com.seg.callMaterial.model.dto.FilterBomDataDTO;
import com.seg.callMaterial.model.dto.FilterBomDataSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;

import org.springframework.web.multipart.MultipartFile;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

/**
 * <p>
 * 过滤掉的物料 服务类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-24
 */
public interface FilterBomDataService extends IService<FilterBomDataDO> {

    /**
     * 查询一个
     */
    FilterBomDataVO findOne(FilterBomDataSearchDTO filterBomDataSearchDTO);

    /**
     * 查询清单
     */
    List<FilterBomDataVO> findList(FilterBomDataSearchDTO filterBomDataSearchDTO);

    /**
     * 查询分页
     */
    IPage<FilterBomDataVO> findPage(IPageNumDTO iPageNumDTO, FilterBomDataSearchDTO filterBomDataSearchDTO);

    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<FilterBomDataDTO> filterBomDataDTOList);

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
