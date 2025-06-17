package com.seg.callMaterial.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.callMaterial.entity.ComponentUseCountDO;
import com.seg.callMaterial.model.dto.ComponentUseCountDTO;
import com.seg.callMaterial.model.dto.ComponentUseCountSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.callMaterial.model.vo.ComponentUseCountVO;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-02-27
 */
public interface ComponentUseCountService extends IService<ComponentUseCountDO> {

    /**
     * 查询一个
     */
    ComponentUseCountVO findOne(ComponentUseCountSearchDTO componentUseCountSearchDTO);

    /**
     * 查询清单
     */
    List<ComponentUseCountVO> findList(ComponentUseCountSearchDTO componentUseCountSearchDTO);

    /**
     * 查询分页
     */
    IPage<ComponentUseCountVO> findPage(IPageNumDTO iPageNumDTO, ComponentUseCountSearchDTO componentUseCountSearchDTO);

    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<ComponentUseCountDTO> componentUseCountDTOList);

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

    /** 计算原材料消耗计数 **/
    boolean calculateComponentUsage();

    boolean updateRemainCountList(List<ComponentUseCountDTO> componentUseCountDTOList);

    List<ComponentUseCountVO> updateSapRemainCountList(String lineCode, String component);
}
