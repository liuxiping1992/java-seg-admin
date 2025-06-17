package com.seg.callMaterial.service;

import cn.hutool.json.JSONArray;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.entity.PvbMaterialDO;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.callMaterial.model.vo.PvbMaterialVO;
import com.seg.callMaterial.model.dto.PvbMaterialDTO;
import com.seg.callMaterial.model.dto.PvbMaterialSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;

import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

/**
 * <p>
 * PVB中的总成号 服务类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-03-22
 */
public interface PvbMaterialService extends IService<PvbMaterialDO> {

    /**
     * 查询一个
     */
    PvbMaterialVO findOne(PvbMaterialSearchDTO pvbMaterialSearchDTO);

    /**
     * 查询清单
     */
    List<PvbMaterialVO> findList(PvbMaterialSearchDTO pvbMaterialSearchDTO);

    /**
     * 查询分页
     */
    IPage<PvbMaterialVO> findPage(IPageNumDTO iPageNumDTO, PvbMaterialSearchDTO pvbMaterialSearchDTO);

    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<PvbMaterialDTO> pvbMaterialDTOList);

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

    /**
     * Excel导入BOM
     */
    boolean importBOM(MultipartFile file, String id) throws IOException;

    /** 通过BOM_TRANSFER获得Excel **/
    void exportExcelByBOMTRANSFER_v1(String plant, String material, HttpServletResponse response) throws Exception;

    JSONArray createRowsByBOMTRANSFER_v1(String plant, String material, boolean format);

    /** 通过CS12的BAPI获得Excel */
    void exportExcelByCS12_v1(String plant, String material, HttpServletResponse response) throws Exception ;

    /**
     * 根据总成号在CS12中获得生产BOM的Rows
     */
    JSONArray createRowsByCS12_v1(String plant, String material, boolean format);

    /** 通过CS12的BAPI获得Excel */
    void exportExcelByCS12_v2(String plant, String material, HttpServletResponse response) throws Exception ;

    /**
     * 根据总成号在CS12中获得生产BOM的Rows
     */
    JSONArray createRowsByCS12_v2(String plant, String material, boolean format);
}
