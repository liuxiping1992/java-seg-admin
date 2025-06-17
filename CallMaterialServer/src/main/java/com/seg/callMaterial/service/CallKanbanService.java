package com.seg.callMaterial.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.callMaterial.entity.CallKanbanDO;
import com.seg.callMaterial.model.dto.CallKanbanDTO;
import com.seg.callMaterial.model.dto.CallKanbanSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.callMaterial.model.vo.CallKanbanVO;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * <p>
 * 看板叫料 服务类
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-03-19
 */
public interface CallKanbanService extends IService<CallKanbanDO> {

    /**
     * 查询一个
     */
    CallKanbanVO findOne(CallKanbanSearchDTO callKanbanSearchDTO);

    /**
     * 查询清单
     */
    List<CallKanbanVO> findList(CallKanbanSearchDTO callKanbanSearchDTO);

    /**
     * 没有成功的数量
     */
    Long getNoSuccessCount();

    /**
     * 根据产线代码查询清单没有成功的清单
     */
    List<CallKanbanVO> getNoSuccessListByLineCode(String lineCode);

    /**
     * 查询分页
     */
    IPage<CallKanbanVO> findPage(IPageNumDTO iPageNumDTO, CallKanbanSearchDTO callKanbanSearchDTO);

    /**
     * 状态切换至等待叫料
     */
    boolean changeStateTOWait(List<String> ids);

    /**
     * 状态切换至等待叫料
     */
    boolean changeStateTOCancel(List<String> ids);

    /**
     * 添加补偿看板需求
     */
    boolean addTypeIsManual(CallKanbanDTO callKanbanDTO);

    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<CallKanbanDTO> callKanbanDTOList);

    /**
     * 根据ids，删除
     */
    boolean deleteByID(List<String> ids);

    /**
     * 运行SAP看板叫料ByIds
     */
    boolean runSAPCallKanBanByIds(List<String> ids);

    /**
     * 运行SAP看板叫料
     */
    boolean runSAPCallKanBan(int max);

    /**
     * 运行SAP看板叫料时间最早的一个
     */
    boolean runSAPCallKanBanTop1();

    /**
     * Excel导入,mode:insert(新增),covering(覆盖)
     */
    boolean importExcel(MultipartFile file, String mode) throws IOException;

    /**
     * Excel导出
     */
    void exportExcel(HttpServletResponse response) throws Exception;
}
