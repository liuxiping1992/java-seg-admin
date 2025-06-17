package com.seg.sapRFC.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.sapRFC.entity.OperationLogDO;
import com.seg.exception.ServiceException;
import com.seg.sapRFC.mapper.OperationLogMapper;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.sapRFC.model.dto.OperationLogDTO;
import com.seg.sapRFC.model.dto.OperationLogSearchDTO;
import com.seg.model.response.Result;
import com.seg.sapRFC.model.vo.OperationLogVO;
import com.seg.sapRFC.service.OperationLogService;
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
 * @since 2024-01-23
 */
@Service
@DS("sapRfcServer")
public class OperationLogServiceImpl extends ServiceImpl<OperationLogMapper, OperationLogDO> implements OperationLogService {

    @Resource
    private OperationLogMapper operationLogMapper;

    /**
     * 查询一个
     */
    @Override
    public OperationLogVO findOne(OperationLogSearchDTO searchDTO){
        LambdaQueryWrapper<OperationLogDO> qw = getQueryWrapper(searchDTO);
        OperationLogDO operationLogDO = operationLogMapper.selectOne(qw);
        return BeanUtil.copyProperties(operationLogDO, OperationLogVO.class);
    }

    /**
     * 查询清单
     */
    @Override
    public List<OperationLogVO> findList(OperationLogSearchDTO searchDTO){
        LambdaQueryWrapper<OperationLogDO> qw = getQueryWrapper(searchDTO);
        List<OperationLogDO> operationLogDOList = operationLogMapper.selectList(qw);
        return BeanUtil.copyToList(operationLogDOList, OperationLogVO.class);
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<OperationLogVO> findPage(IPageNumDTO iPageNumDTO, OperationLogSearchDTO searchDTO){
        Page<OperationLogDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<OperationLogDO> qw = getQueryWrapper(searchDTO);
        IPage<OperationLogDO> iPageOperationLogDO = this.page(page, qw);
        return iPageOperationLogDO.convert(operationLogDO -> BeanUtil.copyProperties(operationLogDO, OperationLogVO.class) );
    }


    /**
     * 批量新增或者更新
     */
    @Override
    public boolean saveOrUpdateList(List<OperationLogDTO> operationLogDTOList){
        List<OperationLogDO> operationLogDOList = BeanUtil.copyToList(operationLogDTOList, OperationLogDO.class);
        if(operationLogDOList.size()==0){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "没有需要更新或新增的数据！");
        }
        operationLogDOList.forEach(i -> {
            /*更新*/
            if (!StrUtil.isBlankIfStr(i.getId())) {
                i.setCreateTime(null);
                /*新建*/
            } else {
                i.setCreateTime(new Date());
            }
        });
        return this.saveOrUpdateBatch(operationLogDOList);
    }


    /**
     * 根据ids，删除
     */
    @Override
    public boolean deleteByID(List<String> ids){
        return this.removeBatchByIds(ids);
    }


    public LambdaQueryWrapper<OperationLogDO> getQueryWrapper(OperationLogSearchDTO searchDTO){
        return Wrappers.<OperationLogDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getId()), OperationLogDO::getId, searchDTO.getId())
                .like(!StrUtil.isBlank(searchDTO.getIp()), OperationLogDO::getIp, searchDTO.getIp())
                .like(!StrUtil.isBlank(searchDTO.getRequestUrl()), OperationLogDO::getRequestUrl, searchDTO.getRequestUrl())
                .like(!StrUtil.isBlank(searchDTO.getMethod()), OperationLogDO::getMethod, searchDTO.getMethod())
                .like(!StrUtil.isBlank(searchDTO.getResult()), OperationLogDO::getResult, searchDTO.getResult())
                .like(!StrUtil.isBlank(searchDTO.getParameter()), OperationLogDO::getParameter, searchDTO.getParameter())
                .like(!StrUtil.isBlank(searchDTO.getResultValue()), OperationLogDO::getResultValue, searchDTO.getResultValue())
                .like(!StrUtil.isBlank(searchDTO.getExString()), OperationLogDO::getExString, searchDTO.getExString())
                .like(!StrUtil.isBlank(searchDTO.getContent()), OperationLogDO::getContent, searchDTO.getContent())
                .like(!StrUtil.isBlank(searchDTO.getNotes()), OperationLogDO::getNotes, searchDTO.getNotes())
                .like(!StrUtil.isBlank(searchDTO.getUserName()), OperationLogDO::getUserName, searchDTO.getUserName())
                .between(
                    searchDTO.getStartCreateTime()!=null&&searchDTO.getEndCreateTime()!=null,
                    OperationLogDO::getCreateTime,searchDTO.getStartCreateTime(),searchDTO.getEndCreateTime()
                )
                .orderByDesc(OperationLogDO::getCreateTime)
                ;
    }




}


