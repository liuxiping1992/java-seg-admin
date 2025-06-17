package com.seg.callMaterial.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.entity.PvbStocksDO;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.callMaterial.model.vo.PvbStocksVO;
import com.seg.callMaterial.model.dto.PvbStocksDTO;
import com.seg.callMaterial.model.dto.PvbStocksSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;

import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

/**
 * <p>
 * PVB库存信息 服务类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-25
 */
public interface PvbStocksService extends IService<PvbStocksDO> {

    /**
     * 查询一个
     */
    PvbStocksVO findOne(PvbStocksSearchDTO pvbStocksSearchDTO);

    /**
     * 查询清单
     */
    List<PvbStocksVO> findList(PvbStocksSearchDTO pvbStocksSearchDTO);

    /**
     * 查询分页
     */
    IPage<PvbStocksVO> findPage(IPageNumDTO iPageNumDTO, PvbStocksSearchDTO pvbStocksSearchDTO);

    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<PvbStocksDTO> pvbStocksDTOList);

    /**
     * 根据PVB代码和零件号码删除
     */
    boolean deleteByPvbCodeAndComponent(List<PvbStocksDTO> pvbStocksDTOList);

    /**
     * Excel导入,mode:insert(新增),covering(覆盖)
     */
    boolean importExcel(MultipartFile file, String mode) throws IOException;

    /**
     * Excel导出
     */
    void exportExcel(HttpServletResponse response) throws Exception;
}
