package com.seg.sapRFC.serviceFormal;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.seg.sapRFC.entity.ApikeyFormalDO;
import com.seg.sapRFC.model.dto.ApikeyDTO;
import com.seg.sapRFC.model.dto.ApikeySearchDTO;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.sapRFC.model.vo.ApikeyVO;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-07
 */
public interface ApikeyFormalService extends IService<ApikeyFormalDO> {

    boolean checkApiKey(String apikey);

    /**
     * 根据apikey获取
     */
    ApikeyVO findByApiKey(String apikey);

    /**
     * 根据apikey获取keyName
     */
    String findKeyNameByApiKey(String apikey);

    /**
     * 查询清单
     */
    List<ApikeyVO> findList(ApikeySearchDTO apikeySearchDTO);

    /**
     * 查询分页
     */
    IPage<ApikeyVO> findPage(IPageNumDTO iPageNumDTO, ApikeySearchDTO apikeySearchDTO);

    /**
     * 创建APIKEY
     */
    ApikeyVO save(ApikeyDTO apikeyDTO);

    /**
     * 根据keyName删除
     */
    boolean deleteByKeyNameList(List<String> keyNameList);
}
