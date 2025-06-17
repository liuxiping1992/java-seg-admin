package com.seg.callMaterial.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.callMaterial.entity.BasePvbInfoDO;
import com.seg.callMaterial.model.dto.BasePvbInfoDTO;
import com.seg.callMaterial.model.dto.BasePvbInfoSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.callMaterial.model.vo.BasePvbInfoVO;
import com.seg.callMaterial.model.vo.ValueLablelVO;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * <p>
 * PVB基础信息 服务类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-25
 */
public interface BasePvbInfoService extends IService<BasePvbInfoDO> {

    /**
     * 查询一个
     */
    BasePvbInfoVO findOne(BasePvbInfoSearchDTO basePvbInfoSearchDTO);

    /**
     * 查询清单
     */
    List<BasePvbInfoVO> findList(BasePvbInfoSearchDTO basePvbInfoSearchDTO);

    /**
     * 查询分页
     */
    IPage<BasePvbInfoVO> findPage(IPageNumDTO iPageNumDTO, BasePvbInfoSearchDTO basePvbInfoSearchDTO);

    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<BasePvbInfoDTO> basePvbInfoDTOList);

    /**
     * 根据PVB代码删除
     */
    int deleteByPvbCode(List<String> ids);

    /**
     * Excel导入,mode:insert(新增),covering(覆盖)
     */
    boolean importExcel(MultipartFile file, String mode) throws IOException;

    /**
     * Excel导出
     */
    void exportExcel(HttpServletResponse response) throws Exception;

    /**
     * 获得LineCode的ValueValueLabel
     */
    List<ValueLablelVO> getLineCodeLabelVO();

    /**
     * 通过LoginUserId获得LineCode的ValueLablel
     */
    List<ValueLablelVO>  getLineCodeLablelVOByLoginUserId();

    /**
     * 获得PvbCode的ValueValueLabel
     */
    List<ValueLablelVO> getPvbCodeLabelVO();

    /**
     * 获得产线和总成的ValueValueLabel
     */
    List<ValueLablelVO> getLineCodeMaterialLabelVO();

    /**
     * ByLineCode获得产线和总成的ValueLablel
     */
    List<ValueLablelVO> getLineCodeMaterialLableVOByLineCode(String lineCode);

    /**
     * 班长获得产线和总成的ValueLabel
     */
    List<ValueLablelVO> getShiftLineCodeMaterialLabelVO();
}
