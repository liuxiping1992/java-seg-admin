package com.seg.sapRFC.serviceDebug.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.sapRFC.entity.SapDebugFuncSearchDO;
import com.seg.exception.ServiceException;
import com.seg.sapRFC.mapper.SapDebugFuncSearchMapper;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.sapRFC.model.dto.SapFuncSearchDTO;
import com.seg.sapRFC.model.dto.SapFuncSearchSearchDTO;
import com.seg.model.response.Result;
import com.seg.sapRFC.model.vo.SapFuncSearchVO;
import com.seg.sapRFC.serviceDebug.ISEGSAPDebugService;
import com.seg.sapRFC.serviceDebug.SapDebugFuncSearchService;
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
public class SapDebugFuncSearchServiceImpl extends ServiceImpl<SapDebugFuncSearchMapper, SapDebugFuncSearchDO> implements SapDebugFuncSearchService {

    @Resource
    private ISEGSAPDebugService isegsapDebugService;
    @Resource
    private SapDebugFuncSearchMapper sapDebugFuncSearchMapper;

    /**
     * 查询一个
     */
    @Override
    public SapFuncSearchVO findOne(SapFuncSearchSearchDTO searchDTO) {
        LambdaQueryWrapper<SapDebugFuncSearchDO> qw = getQueryWrapper(searchDTO);
        SapDebugFuncSearchDO sapDebugFuncSearchDO = sapDebugFuncSearchMapper.selectOne(qw);
        return copy2SapFuncSearchVO(sapDebugFuncSearchDO);
    }

    /**
     * 查询清单
     */
    @Override
    public List<SapFuncSearchVO> findList(SapFuncSearchSearchDTO searchDTO) {
        LambdaQueryWrapper<SapDebugFuncSearchDO> qw = getQueryWrapper(searchDTO);
        List<SapDebugFuncSearchDO> sapDebugFuncSearchDOList = sapDebugFuncSearchMapper.selectList(qw);
        return copyList2SapFuncSearchVO(sapDebugFuncSearchDOList);
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<SapFuncSearchVO> findPage(IPageNumDTO iPageNumDTO, SapFuncSearchSearchDTO searchDTO) {
        Page<SapDebugFuncSearchDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<SapDebugFuncSearchDO> qw = getQueryWrapper(searchDTO);
        IPage<SapDebugFuncSearchDO> iPageSapFuncSearchDO = this.page(page, qw);
        return iPageSapFuncSearchDO.convert(this::copy2SapFuncSearchVO);
    }

    @Override
    public boolean syncData(List<SapDebugFuncSearchDO> sapDebugFuncSearchDOList) {
        this.deleteAll();
        return this.saveOrUpdateBatch(sapDebugFuncSearchDOList);
    }


    /**
     * 批量新增或者更新
     */
    @Override
    public boolean saveOrUpdateList(List<SapFuncSearchDTO> sapFuncSearchDTOList) {
        List<SapDebugFuncSearchDO> sapDebugFuncSearchDOList = BeanUtil.copyToList(sapFuncSearchDTOList, SapDebugFuncSearchDO.class);
        sapDebugFuncSearchDOList.forEach(i -> {
            /*更新*/
            if (!StrUtil.isBlankIfStr(i.getId())) {
                i.setCreateTime(null);
                i.setUpdateTime(new Date());
                /*新建*/
            } else {
                i.setCreateTime(new Date());
                i.setUpdateTime(new Date());
            }
        });
        return this.saveOrUpdateBatch(sapDebugFuncSearchDOList);
    }

    @Override
    public boolean deleteAll() {
        return this.remove(Wrappers.<SapDebugFuncSearchDO>lambdaQuery()
                .ne(SapDebugFuncSearchDO::getId, "null"));
    }


    /**
     * 根据ids，删除
     */
    @Override
    public boolean deleteByID(List<String> ids) {
        return this.removeBatchByIds(ids);
    }

    @Override
    public JSONObject getFunctionInOut(String functionName) {
        if(StrUtil.isBlank(functionName)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "functionName is Blank");
        }
        SapDebugFuncSearchDO sapDebugFuncSearchDO = this.baseMapper.selectOne( Wrappers.<SapDebugFuncSearchDO>lambdaQuery()
                .eq(SapDebugFuncSearchDO::getFuncname, functionName));
        String params = sapDebugFuncSearchDO.getParams();
        if(StrUtil.isBlank(params)){
            JSONObject jsonObject = isegsapDebugService.getAnyFunctionInOut(functionName);
            params = JSONUtil.toJsonStr(jsonObject);
            sapDebugFuncSearchDO.setParams(params);
            this.updateById(sapDebugFuncSearchDO);
        }
        return JSONUtil.parseObj(params);
    }


    public LambdaQueryWrapper<SapDebugFuncSearchDO> getQueryWrapper(SapFuncSearchSearchDTO searchDTO) {
        return Wrappers.<SapDebugFuncSearchDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getId()), SapDebugFuncSearchDO::getId, searchDTO.getId())
                .like(!StrUtil.isBlank(searchDTO.getHost()), SapDebugFuncSearchDO::getHost, searchDTO.getHost())
                .like(!StrUtil.isBlank(searchDTO.getAppl()), SapDebugFuncSearchDO::getAppl, searchDTO.getAppl())
                .like(!StrUtil.isBlank(searchDTO.getStext()), SapDebugFuncSearchDO::getStext, searchDTO.getStext())
                .like(!StrUtil.isBlank(searchDTO.getGroupName()), SapDebugFuncSearchDO::getGroupName, searchDTO.getGroupName())
                .like(!StrUtil.isBlank(searchDTO.getFuncname()), SapDebugFuncSearchDO::getFuncname, searchDTO.getFuncname())
                .eq(!StrUtil.isBlank(searchDTO.getParams()), SapDebugFuncSearchDO::getParams, searchDTO.getParams())
                .between(
                        searchDTO.getStartCreateTime() != null && searchDTO.getEndCreateTime() != null,
                        SapDebugFuncSearchDO::getCreateTime, searchDTO.getStartCreateTime(), searchDTO.getEndCreateTime()
                )
                .orderByDesc(SapDebugFuncSearchDO::getCreateTime)
                ;
    }

    private SapFuncSearchVO copy2SapFuncSearchVO(SapDebugFuncSearchDO source) {
        try {
            SapFuncSearchVO target = new SapFuncSearchVO();
            BeanUtil.copyProperties(source, target);
            return target;
        }catch (Exception e){
            return null;
        }
    }
    private List<SapFuncSearchVO> copyList2SapFuncSearchVO(List<SapDebugFuncSearchDO> sources){
        try {
            return BeanUtil.copyToList(sources, SapFuncSearchVO.class);
        }catch (Exception e){
            return null;
        }
    }

}


