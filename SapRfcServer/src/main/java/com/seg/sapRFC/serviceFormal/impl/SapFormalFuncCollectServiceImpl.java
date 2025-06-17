package com.seg.sapRFC.serviceFormal.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.sapRFC.entity.SapFormalFuncCollectDO;
import com.seg.sapRFC.mapper.SapFormalFuncCollectMapper;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.sapRFC.model.dto.SapFuncCollectDTO;
import com.seg.sapRFC.model.dto.SapFuncCollectSearchDTO;
import com.seg.sapRFC.model.vo.SapFuncCollectVO;
import com.seg.sapRFC.serviceFormal.ApikeyFormalService;
import com.seg.sapRFC.serviceFormal.SapFormalFuncCollectService;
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
public class SapFormalFuncCollectServiceImpl extends ServiceImpl<SapFormalFuncCollectMapper, SapFormalFuncCollectDO> implements SapFormalFuncCollectService {

    @Resource
    private SapFormalFuncCollectMapper sapFormalFuncCollectMapper;
    @Resource
    private ApikeyFormalService apikeyFormalService;
    /**
     * 查询一个
     */
    @Override
    public SapFuncCollectVO findOne(SapFuncCollectSearchDTO searchDTO) {
        LambdaQueryWrapper<SapFormalFuncCollectDO> qw = getQueryWrapper(searchDTO);
        SapFormalFuncCollectDO sapFormalFuncCollectDO = sapFormalFuncCollectMapper.selectOne(qw);
        return copy2SapFuncCollectVO(sapFormalFuncCollectDO);
    }

    /**
     * 查询清单
     */
    @Override
    public List<SapFuncCollectVO> findList(SapFuncCollectSearchDTO searchDTO) {
        LambdaQueryWrapper<SapFormalFuncCollectDO> qw = getQueryWrapper(searchDTO);
        List<SapFormalFuncCollectDO> sapFormalFuncCollectDOList = sapFormalFuncCollectMapper.selectList(qw);
        return copyList2SapFuncCollectVO(sapFormalFuncCollectDOList);
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<SapFuncCollectVO> findPage(IPageNumDTO iPageNumDTO, SapFuncCollectSearchDTO searchDTO) {
        Page<SapFormalFuncCollectDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<SapFormalFuncCollectDO> qw = getQueryWrapper(searchDTO);
        IPage<SapFormalFuncCollectDO> iPageSapFuncCollectDO = this.page(page, qw);
        return iPageSapFuncCollectDO.convert(this::copy2SapFuncCollectVO);
    }


    /**
     * 批量新增或者更新
     */
    @Override
    public boolean saveOrUpdateList(List<SapFuncCollectDTO> sapFuncCollectDTOList) {
        List<SapFormalFuncCollectDO> sapFormalFuncCollectDOList = BeanUtil.copyToList(sapFuncCollectDTOList, SapFormalFuncCollectDO.class);
        sapFormalFuncCollectDOList.forEach(i -> {
            if (!StrUtil.isBlankIfStr(i.getId())) {
                i.setCreateTime(null);
                i.setUpdateTime(new Date());
            } else {
                String keyName = i.getKeyName();
                if(keyName.length() == 36){
                    String temp = apikeyFormalService.findKeyNameByApiKey(i.getKeyName());
                    i.setKeyName(temp);
                }
                i.setCreateTime(new Date());
                i.setUpdateTime(new Date());
            }
        });
        return this.saveOrUpdateBatch(sapFormalFuncCollectDOList);
    }


    /**
     * 根据ids，删除
     */
    @Override
    public boolean deleteByID(List<String> ids) {
        return this.removeBatchByIds(ids);
    }




    public LambdaQueryWrapper<SapFormalFuncCollectDO> getQueryWrapper(SapFuncCollectSearchDTO searchDTO) {
        return Wrappers.<SapFormalFuncCollectDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getId()), SapFormalFuncCollectDO::getId, searchDTO.getId())
                .like(!StrUtil.isBlank(searchDTO.getKeyName()), SapFormalFuncCollectDO::getKeyName, searchDTO.getKeyName())
                .like(!StrUtil.isBlank(searchDTO.getDescription()), SapFormalFuncCollectDO::getDescription, searchDTO.getDescription())
                .eq(!StrUtil.isBlank(searchDTO.getNotes()), SapFormalFuncCollectDO::getNotes, searchDTO.getNotes())
                .eq(!StrUtil.isBlank(searchDTO.getGroupName()), SapFormalFuncCollectDO::getGroupName, searchDTO.getGroupName())
                .like(!StrUtil.isBlank(searchDTO.getFuncname()), SapFormalFuncCollectDO::getFuncname, searchDTO.getFuncname())
                .eq(!StrUtil.isBlank(searchDTO.getParams()), SapFormalFuncCollectDO::getParams, searchDTO.getParams())
                .between(
                        searchDTO.getStartCreateTime() != null && searchDTO.getEndCreateTime() != null,
                        SapFormalFuncCollectDO::getCreateTime, searchDTO.getStartCreateTime(), searchDTO.getEndCreateTime()
                )
                .orderByAsc(SapFormalFuncCollectDO::getKeyName)
                .orderByAsc(SapFormalFuncCollectDO::getFuncname)
                ;
    }

    private SapFuncCollectVO copy2SapFuncCollectVO(SapFormalFuncCollectDO source) {
        try {
            SapFuncCollectVO target = new SapFuncCollectVO();
            BeanUtil.copyProperties(source, target);
            return target;
        }catch (Exception e){
            return null;
        }
    }
    private List<SapFuncCollectVO> copyList2SapFuncCollectVO(List<SapFormalFuncCollectDO> sources){
        try {
            return BeanUtil.copyToList(sources, SapFuncCollectVO.class);
        }catch (Exception e){
            return null;
        }
    }
}


