package com.seg.sapRFC.serviceDebug.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.sapRFC.entity.SapDebugRfcLogDO;
import com.seg.sapRFC.mapper.SapDebugRfcLogMapper;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.sapRFC.model.dto.SapRfcLogDTO;
import com.seg.sapRFC.model.dto.SapRfcLogSearchDTO;
import com.seg.sapRFC.model.vo.SapRfcLogVO;
import com.seg.sapRFC.serviceDebug.SapDebugRfcLogService;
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
@DS("sapRfcServer")
public class SapDebugRfcLogServiceImpl extends ServiceImpl<SapDebugRfcLogMapper, SapDebugRfcLogDO> implements SapDebugRfcLogService {

    @Resource
    private SapDebugRfcLogMapper sapDebugRfcLogMapper;

    /**
     * 查询一个
     */
    @Override
    public SapRfcLogVO findOne(SapRfcLogSearchDTO searchDTO) {
        LambdaQueryWrapper<SapDebugRfcLogDO> qw = getQueryWrapper(searchDTO);
        SapDebugRfcLogDO sapDebugRfcLogDO = sapDebugRfcLogMapper.selectOne(qw);
        return copy2SapRfcLogVO(sapDebugRfcLogDO);
    }

    /**
     * 查询清单
     */
    @Override
    public List<SapRfcLogVO> findList(SapRfcLogSearchDTO searchDTO) {
        LambdaQueryWrapper<SapDebugRfcLogDO> qw = getQueryWrapper(searchDTO);
        List<SapDebugRfcLogDO> sapDebugRfcLogDOList = sapDebugRfcLogMapper.selectList(qw);
        return copyList2SapRfcLogVO(sapDebugRfcLogDOList);
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<SapRfcLogVO> findPage(IPageNumDTO iPageNumDTO, SapRfcLogSearchDTO searchDTO) {
        Page<SapDebugRfcLogDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<SapDebugRfcLogDO> qw = getQueryWrapper(searchDTO);
        IPage<SapDebugRfcLogDO> iPageSapRfcLogDO = this.page(page, qw);
        return iPageSapRfcLogDO.convert(this::copy2SapRfcLogVO);
    }


    /**
     * 批量新增或者更新
     */
    @Override
    public boolean saveOrUpdateList(List<SapRfcLogDTO> sapRfcLogDTOList) {
        List<SapDebugRfcLogDO> sapDebugRfcLogDOList = BeanUtil.copyToList(sapRfcLogDTOList, SapDebugRfcLogDO.class);
        sapDebugRfcLogDOList.forEach(i -> {
            if (!StrUtil.isBlankIfStr(i.getId())) {
                i.setCreateTime(null);
            } else {
                i.setCreateTime(new Date());
            }
        });
        return this.saveOrUpdateBatch(sapDebugRfcLogDOList);
    }


    /**
     * 根据ids，删除
     */
    @Override
    public boolean deleteByID(List<String> ids) {
        return this.removeBatchByIds(ids);
    }


    public LambdaQueryWrapper<SapDebugRfcLogDO> getQueryWrapper(SapRfcLogSearchDTO searchDTO) {
        return Wrappers.<SapDebugRfcLogDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getId()), SapDebugRfcLogDO::getId, searchDTO.getId())
                .eq(!StrUtil.isBlank(searchDTO.getKeyName()), SapDebugRfcLogDO::getKeyName, searchDTO.getKeyName())
                .eq(!StrUtil.isBlank(searchDTO.getFunctionName()), SapDebugRfcLogDO::getFunctionName, searchDTO.getFunctionName())
                .eq(searchDTO.getStatus() != null, SapDebugRfcLogDO::getStatus, searchDTO.getStatus())
                .eq(!StrUtil.isBlank(searchDTO.getParams()), SapDebugRfcLogDO::getParams, searchDTO.getParams())
                .eq(!StrUtil.isBlank(searchDTO.getResult()), SapDebugRfcLogDO::getResult, searchDTO.getResult())
                .eq(!StrUtil.isBlank(searchDTO.getExString()), SapDebugRfcLogDO::getExString, searchDTO.getExString())
                .between(
                        searchDTO.getStartCreateTime() != null && searchDTO.getEndCreateTime() != null,
                        SapDebugRfcLogDO::getCreateTime, searchDTO.getStartCreateTime(), searchDTO.getEndCreateTime()
                )
                .orderByDesc(SapDebugRfcLogDO::getCreateTime)
                ;
    }


    private SapRfcLogVO copy2SapRfcLogVO(SapDebugRfcLogDO source) {
        try {
            SapRfcLogVO target = new SapRfcLogVO();
            BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    private List<SapRfcLogVO> copyList2SapRfcLogVO(List<SapDebugRfcLogDO> sources) {
        try {
            return BeanUtil.copyToList(sources, SapRfcLogVO.class);
        } catch (Exception e) {
            return null;
        }
    }


}


