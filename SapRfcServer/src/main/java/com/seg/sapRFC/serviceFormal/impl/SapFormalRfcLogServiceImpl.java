package com.seg.sapRFC.serviceFormal.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.sapRFC.entity.SapFormalRfcLogDO;
import com.seg.sapRFC.mapper.SapFormalRfcLogMapper;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.sapRFC.model.dto.SapRfcLogDTO;
import com.seg.sapRFC.model.dto.SapRfcLogSearchDTO;
import com.seg.sapRFC.model.vo.SapRfcLogVO;
import com.seg.sapRFC.serviceFormal.SapFormalRfcLogService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 操作日志 服务实现类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-08
 */
@Service
public class SapFormalRfcLogServiceImpl extends ServiceImpl<SapFormalRfcLogMapper, SapFormalRfcLogDO> implements SapFormalRfcLogService {

    @Resource
    private SapFormalRfcLogMapper sapFormalRfcLogMapper;

    /**
     * 查询一个
     */
    @Override
    public SapRfcLogVO findOne(SapRfcLogSearchDTO searchDTO) {
        LambdaQueryWrapper<SapFormalRfcLogDO> qw = getQueryWrapper(searchDTO);
        SapFormalRfcLogDO sapFormalRfcLogDO = sapFormalRfcLogMapper.selectOne(qw);
        return copy2SapRfcLogVO(sapFormalRfcLogDO);
    }

    /**
     * 查询清单
     */
    @Override
    public List<SapRfcLogVO> findList(SapRfcLogSearchDTO searchDTO) {
        LambdaQueryWrapper<SapFormalRfcLogDO> qw = getQueryWrapper(searchDTO);
        List<SapFormalRfcLogDO> sapFormalRfcLogDOList = sapFormalRfcLogMapper.selectList(qw);
        return copyList2SapRfcLogVO(sapFormalRfcLogDOList);
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<SapRfcLogVO> findPage(IPageNumDTO iPageNumDTO, SapRfcLogSearchDTO searchDTO) {
        Page<SapFormalRfcLogDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<SapFormalRfcLogDO> qw = getQueryWrapper(searchDTO);
        IPage<SapFormalRfcLogDO> iPageSapRfcLogDO = this.page(page, qw);
        return iPageSapRfcLogDO.convert(this::copy2SapRfcLogVO);
    }


    /**
     * 批量新增或者更新
     */
    @Override
    public boolean saveOrUpdateList(List<SapRfcLogDTO> sapRfcLogDTOList) {
        List<SapFormalRfcLogDO> sapFormalRfcLogDOList = BeanUtil.copyToList(sapRfcLogDTOList, SapFormalRfcLogDO.class);
        sapFormalRfcLogDOList.forEach(i -> {
            if (!StrUtil.isBlankIfStr(i.getId())) {
                i.setCreateTime(null);
            } else {
                i.setCreateTime(new Date());
            }
        });
        return this.saveOrUpdateBatch(sapFormalRfcLogDOList);
    }


    /**
     * 根据ids，删除
     */
    @Override
    public boolean deleteByID(List<String> ids) {
        return this.removeBatchByIds(ids);
    }


    public LambdaQueryWrapper<SapFormalRfcLogDO> getQueryWrapper(SapRfcLogSearchDTO searchDTO) {
        return Wrappers.<SapFormalRfcLogDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getId()), SapFormalRfcLogDO::getId, searchDTO.getId())
                .eq(!StrUtil.isBlank(searchDTO.getKeyName()), SapFormalRfcLogDO::getKeyName, searchDTO.getKeyName())
                .eq(!StrUtil.isBlank(searchDTO.getFunctionName()), SapFormalRfcLogDO::getFunctionName, searchDTO.getFunctionName())
                .eq(searchDTO.getStatus() != null, SapFormalRfcLogDO::getStatus, searchDTO.getStatus())
                .eq(!StrUtil.isBlank(searchDTO.getParams()), SapFormalRfcLogDO::getParams, searchDTO.getParams())
                .eq(!StrUtil.isBlank(searchDTO.getResult()), SapFormalRfcLogDO::getResult, searchDTO.getResult())
                .eq(!StrUtil.isBlank(searchDTO.getExString()), SapFormalRfcLogDO::getExString, searchDTO.getExString())
                .between(
                        searchDTO.getStartCreateTime() != null && searchDTO.getEndCreateTime() != null,
                        SapFormalRfcLogDO::getCreateTime, searchDTO.getStartCreateTime(), searchDTO.getEndCreateTime()
                )
                .orderByDesc(SapFormalRfcLogDO::getCreateTime)
                ;
    }


    private SapRfcLogVO copy2SapRfcLogVO(SapFormalRfcLogDO source) {
        try {
            SapRfcLogVO target = new SapRfcLogVO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    private List<SapRfcLogVO> copyList2SapRfcLogVO(List<SapFormalRfcLogDO> sources) {
        try {
            return BeanUtil.copyToList(sources, SapRfcLogVO.class);
        } catch (Exception e) {
            return null;
        }
    }


}


