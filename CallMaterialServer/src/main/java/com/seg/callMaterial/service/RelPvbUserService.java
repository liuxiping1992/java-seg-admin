package com.seg.callMaterial.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.callMaterial.entity.RelPvbUserDO;
import com.seg.callMaterial.model.dto.BasePvbInfoSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.callMaterial.model.dto.RelPvbUserDTO;
import com.seg.callMaterial.model.vo.RelPvbUserVO;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-03-27
 */
public interface RelPvbUserService extends IService<RelPvbUserDO> {

    /**
     * 查询清单
     */
    List<RelPvbUserVO> findList(BasePvbInfoSearchDTO searchDTO);

    /**
     * 查询分页
     */
    IPage<RelPvbUserVO> findPage(IPageNumDTO iPageNumDTO, BasePvbInfoSearchDTO searchDTO);

    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<RelPvbUserDTO> saveList);
}
