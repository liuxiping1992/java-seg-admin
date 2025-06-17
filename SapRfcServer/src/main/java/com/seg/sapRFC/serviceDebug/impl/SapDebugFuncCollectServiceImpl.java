package com.seg.sapRFC.serviceDebug.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.sapRFC.entity.SapDebugFuncCollectDO;
import com.seg.sapRFC.mapper.SapDebugFuncCollectMapper;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.sapRFC.model.dto.SapFuncCollectDTO;
import com.seg.sapRFC.model.dto.SapFuncCollectSearchDTO;
import com.seg.sapRFC.model.vo.SapFuncCollectVO;
import com.seg.sapRFC.serviceDebug.ApikeyDebugService;
import com.seg.sapRFC.serviceDebug.SapDebugFuncCollectService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-09
 */
@Service
@DS("sapRfcServer")
public class SapDebugFuncCollectServiceImpl extends ServiceImpl<SapDebugFuncCollectMapper, SapDebugFuncCollectDO> implements SapDebugFuncCollectService {

    @Resource
    private SapDebugFuncCollectMapper sapDebugFuncCollectMapper;
    @Resource
    private ApikeyDebugService apikeyDebugService;
    /**
     * 查询一个
     */
    @Override
    public SapFuncCollectVO findOne(SapFuncCollectSearchDTO searchDTO) {
        LambdaQueryWrapper<SapDebugFuncCollectDO> qw = getQueryWrapper(searchDTO);
        SapDebugFuncCollectDO sapDebugFuncCollectDO = sapDebugFuncCollectMapper.selectOne(qw);
        return copy2SapFuncCollectVO(sapDebugFuncCollectDO);
    }

    /**
     * 查询清单
     */
    @Override
    public List<SapFuncCollectVO> findList(SapFuncCollectSearchDTO searchDTO) {
        LambdaQueryWrapper<SapDebugFuncCollectDO> qw = getQueryWrapper(searchDTO);
        List<SapDebugFuncCollectDO> sapDebugFuncCollectDOList = sapDebugFuncCollectMapper.selectList(qw);
        return copyList2SapFuncCollectVO(sapDebugFuncCollectDOList);
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<SapFuncCollectVO> findPage(IPageNumDTO iPageNumDTO, SapFuncCollectSearchDTO searchDTO) {
        Page<SapDebugFuncCollectDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<SapDebugFuncCollectDO> qw = getQueryWrapper(searchDTO);
        IPage<SapDebugFuncCollectDO> iPageSapFuncCollectDO = this.page(page, qw);
        return iPageSapFuncCollectDO.convert(this::copy2SapFuncCollectVO);
    }


    /**
     * 批量新增或者更新
     */
    @Override
    public boolean saveOrUpdateList(List<SapFuncCollectDTO> sapFuncCollectDTOList) {
        List<SapDebugFuncCollectDO> sapDebugFuncCollectDOList = BeanUtil.copyToList(sapFuncCollectDTOList, SapDebugFuncCollectDO.class);
        sapDebugFuncCollectDOList.forEach(i -> {
            if (!StrUtil.isBlankIfStr(i.getId())) {
                i.setCreateTime(null);
                i.setUpdateTime(new Date());
            } else {
                String keyName = i.getKeyName();
                if(keyName.length() == 36){
                    String temp = apikeyDebugService.findKeyNameByApiKey(i.getKeyName());
                    i.setKeyName(temp);
                }
                i.setCreateTime(new Date());
                i.setUpdateTime(new Date());
            }
        });
        return this.saveOrUpdateBatch(sapDebugFuncCollectDOList);
    }


    /**
     * 根据ids，删除
     */
    @Override
    public boolean deleteByID(List<String> ids) {
        return this.removeBatchByIds(ids);
    }




    public LambdaQueryWrapper<SapDebugFuncCollectDO> getQueryWrapper(SapFuncCollectSearchDTO searchDTO) {
        return Wrappers.<SapDebugFuncCollectDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getId()), SapDebugFuncCollectDO::getId, searchDTO.getId())
                .like(!StrUtil.isBlank(searchDTO.getKeyName()), SapDebugFuncCollectDO::getKeyName, searchDTO.getKeyName())
                .like(!StrUtil.isBlank(searchDTO.getDescription()), SapDebugFuncCollectDO::getDescription, searchDTO.getDescription())
                .eq(!StrUtil.isBlank(searchDTO.getNotes()), SapDebugFuncCollectDO::getNotes, searchDTO.getNotes())
                .eq(!StrUtil.isBlank(searchDTO.getGroupName()), SapDebugFuncCollectDO::getGroupName, searchDTO.getGroupName())
                .like(!StrUtil.isBlank(searchDTO.getFuncname()), SapDebugFuncCollectDO::getFuncname, searchDTO.getFuncname())
                .eq(!StrUtil.isBlank(searchDTO.getParams()), SapDebugFuncCollectDO::getParams, searchDTO.getParams())
                .between(
                        searchDTO.getStartCreateTime() != null && searchDTO.getEndCreateTime() != null,
                        SapDebugFuncCollectDO::getCreateTime, searchDTO.getStartCreateTime(), searchDTO.getEndCreateTime()
                )
                .orderByAsc(SapDebugFuncCollectDO::getKeyName)
                .orderByAsc(SapDebugFuncCollectDO::getFuncname)
                ;
    }

    private SapFuncCollectVO copy2SapFuncCollectVO(SapDebugFuncCollectDO source) {
        try {
            SapFuncCollectVO target = new SapFuncCollectVO();
            BeanUtil.copyProperties(source, target);
            return target;
        }catch (Exception e){
            return null;
        }
    }
    private List<SapFuncCollectVO> copyList2SapFuncCollectVO(List<SapDebugFuncCollectDO> sources){
        try {
            return BeanUtil.copyToList(sources, SapFuncCollectVO.class);
        }catch (Exception e){
            return null;
        }
    }
}


