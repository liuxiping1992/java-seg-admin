package com.seg.callMaterial.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.callMaterial.entity.ProductionMaterialNeedDO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.callMaterial.model.dto.ProductionMaterialNeedDTO;
import com.seg.callMaterial.model.dto.ProductionMaterialNeedSearchDTO;
import com.seg.callMaterial.model.vo.ProductionMaterialNeedVO;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * <p>
 * 产品总成需求 服务类
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-02-27
 */
public interface ProductionMaterialNeedService extends IService<ProductionMaterialNeedDO> {

    /**
     * 查询一个
     */
    ProductionMaterialNeedVO findOne(ProductionMaterialNeedSearchDTO productionMaterialNeedSearchDTO);

    /**
     * 查询清单
     */
    List<ProductionMaterialNeedVO> findList(ProductionMaterialNeedSearchDTO productionMaterialNeedSearchDTO);

    /**
     * 查询分页
     */
    IPage<ProductionMaterialNeedVO> findPage(IPageNumDTO iPageNumDTO, ProductionMaterialNeedSearchDTO productionMaterialNeedSearchDTO);

    /**
     * 添加补偿总成需求
     */
    boolean addTypeIsManual(ProductionMaterialNeedDTO productionMaterialNeedDTO);

    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<ProductionMaterialNeedDTO> productionMaterialNeedDTOList);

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
