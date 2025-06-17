package com.seg.callMaterial.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.entity.BomOutDataDO;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.callMaterial.model.vo.BomOutDataVO;
import com.seg.callMaterial.model.dto.BomOutDataDTO;
import com.seg.callMaterial.model.dto.BomOutDataSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

/**
 * <p>
 * 整理后的生产bom 服务类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-24
 */
public interface BomOutDataService extends IService<BomOutDataDO> {

    /**
     * 查询一个
     */
    BomOutDataVO findOne(BomOutDataSearchDTO bomOutDataSearchDTO);

    /**
     * 查询清单
     */
    List<BomOutDataVO> findList(BomOutDataSearchDTO bomOutDataSearchDTO);

    /**
     * 查询分页
     */
    IPage<BomOutDataVO> findPage(IPageNumDTO iPageNumDTO, BomOutDataSearchDTO bomOutDataSearchDTO);

    /**
     * 批量新增
     */
    boolean saveList(List<BomOutDataDTO> bomOutDataDTOList);

    /**
     * Excel导出
     */
    void exportExcel(HttpServletResponse response) throws Exception;

    /**
     * Excel导入BOM
     */
    boolean importBOM(MultipartFile file, String material) throws IOException;

    /**
     * 重新获取BOM数据，并更新到DB中
     */
    boolean regainDB();
}
