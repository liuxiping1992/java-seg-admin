package com.seg.callMaterial.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.callMaterial.entity.MaterialUserDO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.callMaterial.model.dto.MaterialUserDTO;
import com.seg.callMaterial.model.dto.MaterialUserSearchDTO;
import com.seg.callMaterial.model.vo.MaterialUserVO;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-04-10
 */
public interface MaterialUserService extends IService<MaterialUserDO> {

    /**
     * 查询一个
     */
    MaterialUserVO findOne(MaterialUserSearchDTO materialUserSearchDTO);

    /**
     * 查询清单
     */
    List<MaterialUserVO> findList(MaterialUserSearchDTO materialUserSearchDTO);

    /**
     * 查询分页
     */
    IPage<MaterialUserVO> findPage(IPageNumDTO iPageNumDTO, MaterialUserSearchDTO materialUserSearchDTO);

    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<MaterialUserDTO> materialUserDTOList);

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
     * 获得下拉菜单-用户姓名/用户id label<=userName, value<=id
     */
    List<Map<String, Object>> getUserNameSelect();
}
