package com.seg.callMaterial.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.callMaterial.entity.LineMaterialRecordDO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.callMaterial.model.dto.LineMaterialRecordDTO;
import com.seg.callMaterial.model.dto.LineMaterialRecordSearchDTO;
import com.seg.callMaterial.model.vo.LineMaterialRecordVO;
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
 * @since 2024-02-28
 */
public interface LineMaterialRecordService extends IService<LineMaterialRecordDO> {

    /**
     * 查询一个
     */
    LineMaterialRecordVO findOne(LineMaterialRecordSearchDTO lineMaterialRecordSearchDTO);

    /**
     * 查询清单
     */
    List<LineMaterialRecordVO> findList(LineMaterialRecordSearchDTO lineMaterialRecordSearchDTO);

    /**
     * 查询分页
     */
    IPage<LineMaterialRecordVO> findPage(IPageNumDTO iPageNumDTO, LineMaterialRecordSearchDTO lineMaterialRecordSearchDTO);

    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<LineMaterialRecordDTO> lineMaterialRecordDTOList);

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
