package com.seg.callMaterial.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.callMaterial.entity.BaseKanbanInfoDO;
import com.seg.callMaterial.model.dto.BaseKanbanInfoDTO;
import com.seg.callMaterial.model.dto.BaseKanbanInfoSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.callMaterial.model.vo.BaseKanbanInfoVO;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * <p>
 * 看板基础信息 服务类
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-01-25
 */
public interface BaseKanbanInfoService extends IService<BaseKanbanInfoDO> {

    /**
     * 查询一个
     */
    BaseKanbanInfoVO findOne(BaseKanbanInfoSearchDTO baseKanbanInfoSearchDTO);

    /**
     * 查询清单
     */
    List<BaseKanbanInfoVO> findList(BaseKanbanInfoSearchDTO baseKanbanInfoSearchDTO);

    /**
     * 查询分页
     */
    IPage<BaseKanbanInfoVO> findPage(IPageNumDTO iPageNumDTO, BaseKanbanInfoSearchDTO baseKanbanInfoSearchDTO);

    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<BaseKanbanInfoDTO> baseKanbanInfoDTOList);

    /**
     * 根据ids，删除
     */
    boolean deleteByID(List<String> ids);

    /**
     * Excle导入,mode:insert(新增),covering(覆盖)
     */
    boolean importExcle(MultipartFile file, String mode) throws IOException;

    /**
     * Excle导出
     */
    void exportExcle(HttpServletResponse response) throws Exception;

    /** 从SAP批量新增或者更新看板基础信息 **/
    boolean saveOrUpdateSapKanbanList();
}
