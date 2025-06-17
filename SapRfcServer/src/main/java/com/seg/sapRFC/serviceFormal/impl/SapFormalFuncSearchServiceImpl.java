package com.seg.sapRFC.serviceFormal.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.sapRFC.entity.SapFormalFuncSearchDO;
import com.seg.exception.ServiceException;
import com.seg.sapRFC.mapper.SapFormalFuncSearchMapper;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.sapRFC.model.dto.SapFuncSearchDTO;
import com.seg.sapRFC.model.dto.SapFuncSearchSearchDTO;
import com.seg.model.response.Result;
import com.seg.sapRFC.model.vo.SapFuncSearchVO;
import com.seg.sapRFC.serviceFormal.ISEGSAPFormalService;
import com.seg.sapRFC.serviceFormal.SapFormalFuncSearchService;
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
public class SapFormalFuncSearchServiceImpl extends ServiceImpl<SapFormalFuncSearchMapper, SapFormalFuncSearchDO> implements SapFormalFuncSearchService {

    @Resource
    private ISEGSAPFormalService isegsapFormalService;
    @Resource
    private SapFormalFuncSearchMapper sapFormalFuncSearchMapper;

    /**
     * 查询一个
     */
    @Override
    public SapFuncSearchVO findOne(SapFuncSearchSearchDTO searchDTO) {
        LambdaQueryWrapper<SapFormalFuncSearchDO> qw = getQueryWrapper(searchDTO);
        SapFormalFuncSearchDO sapFormalFuncSearchDO = sapFormalFuncSearchMapper.selectOne(qw);
        return copy2SapFuncSearchVO(sapFormalFuncSearchDO);
    }

    /**
     * 查询清单
     */
    @Override
    public List<SapFuncSearchVO> findList(SapFuncSearchSearchDTO searchDTO) {
        LambdaQueryWrapper<SapFormalFuncSearchDO> qw = getQueryWrapper(searchDTO);
        List<SapFormalFuncSearchDO> sapFormalFuncSearchDOList = sapFormalFuncSearchMapper.selectList(qw);
        return copyList2SapFuncSearchVO(sapFormalFuncSearchDOList);
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<SapFuncSearchVO> findPage(IPageNumDTO iPageNumDTO, SapFuncSearchSearchDTO searchDTO) {
        Page<SapFormalFuncSearchDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<SapFormalFuncSearchDO> qw = getQueryWrapper(searchDTO);
        IPage<SapFormalFuncSearchDO> iPageSapFuncSearchDO = this.page(page, qw);
        return iPageSapFuncSearchDO.convert(this::copy2SapFuncSearchVO);
    }

    @Override
    public boolean syncData(List<SapFormalFuncSearchDO> sapFormalFuncSearchDOList) {
        this.deleteAll();
        return this.saveOrUpdateBatch(sapFormalFuncSearchDOList);
    }


    /**
     * 批量新增或者更新
     */
    @Override
    public boolean saveOrUpdateList(List<SapFuncSearchDTO> sapFuncSearchDTOList) {
        List<SapFormalFuncSearchDO> sapFormalFuncSearchDOList = BeanUtil.copyToList(sapFuncSearchDTOList, SapFormalFuncSearchDO.class);
        sapFormalFuncSearchDOList.forEach(i -> {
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
        return this.saveOrUpdateBatch(sapFormalFuncSearchDOList);
    }

    @Override
    public boolean deleteAll() {
        return this.remove(Wrappers.<SapFormalFuncSearchDO>lambdaQuery()
                .ne(SapFormalFuncSearchDO::getId, "null"));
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
        SapFormalFuncSearchDO sapFormalFuncSearchDO = this.baseMapper.selectOne( Wrappers.<SapFormalFuncSearchDO>lambdaQuery()
                .eq(SapFormalFuncSearchDO::getFuncname, functionName));
        String params = sapFormalFuncSearchDO.getParams();
        if(StrUtil.isBlank(params)){
            JSONObject jsonObject = isegsapFormalService.getAnyFunctionInOut(functionName);
            params = JSONUtil.toJsonStr(jsonObject);
            sapFormalFuncSearchDO.setParams(params);
            this.updateById(sapFormalFuncSearchDO);
        }
        return JSONUtil.parseObj(params);
    }


    public LambdaQueryWrapper<SapFormalFuncSearchDO> getQueryWrapper(SapFuncSearchSearchDTO searchDTO) {
        return Wrappers.<SapFormalFuncSearchDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getId()), SapFormalFuncSearchDO::getId, searchDTO.getId())
                .like(!StrUtil.isBlank(searchDTO.getHost()), SapFormalFuncSearchDO::getHost, searchDTO.getHost())
                .like(!StrUtil.isBlank(searchDTO.getAppl()), SapFormalFuncSearchDO::getAppl, searchDTO.getAppl())
                .like(!StrUtil.isBlank(searchDTO.getStext()), SapFormalFuncSearchDO::getStext, searchDTO.getStext())
                .like(!StrUtil.isBlank(searchDTO.getGroupName()), SapFormalFuncSearchDO::getGroupName, searchDTO.getGroupName())
                .like(!StrUtil.isBlank(searchDTO.getFuncname()), SapFormalFuncSearchDO::getFuncname, searchDTO.getFuncname())
                .eq(!StrUtil.isBlank(searchDTO.getParams()), SapFormalFuncSearchDO::getParams, searchDTO.getParams())
                .between(
                        searchDTO.getStartCreateTime() != null && searchDTO.getEndCreateTime() != null,
                        SapFormalFuncSearchDO::getCreateTime, searchDTO.getStartCreateTime(), searchDTO.getEndCreateTime()
                )
                .orderByDesc(SapFormalFuncSearchDO::getCreateTime)
                ;
    }

    private SapFuncSearchVO copy2SapFuncSearchVO(SapFormalFuncSearchDO source) {
        try {
            SapFuncSearchVO target = new SapFuncSearchVO();
            BeanUtil.copyProperties(source, target);
            return target;
        }catch (Exception e){
            return null;
        }
    }
    private List<SapFuncSearchVO> copyList2SapFuncSearchVO(List<SapFormalFuncSearchDO> sources){
        try {
            return BeanUtil.copyToList(sources, SapFuncSearchVO.class);
        }catch (Exception e){
            return null;
        }
    }

}


