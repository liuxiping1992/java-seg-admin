package com.seg.sapRFC.serviceDebug.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.sapRFC.constant.SysConstant;
import com.seg.sapRFC.entity.ApikeyDebugDO;
import com.seg.exception.ServiceException;
import com.seg.sapRFC.mapper.ApikeyDebugMapper;
import com.seg.sapRFC.model.dto.ApikeyDTO;
import com.seg.sapRFC.model.dto.ApikeySearchDTO;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import com.seg.sapRFC.model.vo.ApikeyVO;
import com.seg.sapRFC.serviceDebug.ApikeyDebugService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-07
 */
@Service
@DS("sapRfcServer")
public class ApikeyDebugServiceImpl extends ServiceImpl<ApikeyDebugMapper, ApikeyDebugDO> implements ApikeyDebugService {

    @Resource
    private ApikeyDebugMapper apikeyDebugMapper;

    /**
     * 验证ApiKey
     */
    @Override
    @SuppressWarnings("unchecked")
    public boolean checkApiKey(String apikey) {
        if(StrUtil.isBlank(apikey)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "API密钥不能为空");
        }
        String apikeyMD5 = SecureUtil.md5(apikey);
        ApikeyDebugDO apikeyDebugDO = apikeyDebugMapper.selectOne(Wrappers.<ApikeyDebugDO>lambdaQuery()
                .select(ApikeyDebugDO::getKeyName, ApikeyDebugDO::getCreateTime)
                .eq(ApikeyDebugDO::getApikeyMD5, apikeyMD5));
        return apikeyDebugDO != null;
    }

    /**
     * 根据apikey获取
     */
    @Override
    @SuppressWarnings("unchecked")
    public ApikeyVO findByApiKey(String apikey) {
        if(StrUtil.isBlank(apikey)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "API密钥不能为空");
        }
        String apikeyMD5 = SecureUtil.md5(apikey);
        ApikeyDebugDO apikeyDebugDO = apikeyDebugMapper.selectOne(Wrappers.<ApikeyDebugDO>lambdaQuery()
                .select(ApikeyDebugDO::getKeyName, ApikeyDebugDO::getCreateTime)
                        .eq(ApikeyDebugDO::getApikeyMD5, apikeyMD5));
        return apikeyDebugDO == null ? null : BeanUtil.copyProperties(apikeyDebugDO, ApikeyVO.class);
    }

    @Override
    @SuppressWarnings("unchecked")
    public String findKeyNameByApiKey(String apikey) {
        if(StrUtil.isBlank(apikey)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "API密钥不能为空");
        }
        String apikeyMD5 = SecureUtil.md5(apikey);
        ApikeyDebugDO apikeyDebugDO = apikeyDebugMapper.selectOne(Wrappers.<ApikeyDebugDO>lambdaQuery()
                .select(ApikeyDebugDO::getKeyName, ApikeyDebugDO::getCreateTime)
                .eq(ApikeyDebugDO::getApikeyMD5, apikeyMD5));
        return apikeyDebugDO == null ? null : apikeyDebugDO.getKeyName();
    }

    /**
     * 查询清单
     */
    @Override
    @SuppressWarnings("unchecked")
    public List<ApikeyVO> findList(ApikeySearchDTO searchDTO) {
        List<ApikeyDebugDO> apikeyDebugDOList = this.baseMapper.selectList(
                Wrappers.<ApikeyDebugDO>lambdaQuery()
                        .select(ApikeyDebugDO::getKeyName, ApikeyDebugDO::getCreateTime)
                        .eq(!StrUtil.isBlank(searchDTO.getKeyName()), ApikeyDebugDO::getKeyName, searchDTO.getKeyName())
                        .orderByAsc(ApikeyDebugDO::getKeyName)
        );
        return BeanUtil.copyToList(apikeyDebugDOList, ApikeyVO.class);
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<ApikeyVO> findPage(IPageNumDTO iPageNumDTO, ApikeySearchDTO searchDTO) {
        Page<ApikeyDebugDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        IPage<ApikeyDebugDO> iPageApikeyDO = this.page(page,
                Wrappers.<ApikeyDebugDO>lambdaQuery()
                        .eq(!StrUtil.isBlank(searchDTO.getKeyName()), ApikeyDebugDO::getKeyName, searchDTO.getKeyName())
                        .orderByAsc(ApikeyDebugDO::getKeyName)
        );
        return iPageApikeyDO.convert(apikeyDebugDO -> BeanUtil.copyProperties(apikeyDebugDO, ApikeyVO.class));
    }


    /**
     * 创建APIKEY
     */
    @Override
    public ApikeyVO save(ApikeyDTO apikeyDTO) {
        String keyName = apikeyDTO.getKeyName();
        if(StrUtil.isBlank(keyName)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "密钥名称不能为空");
        }
        List<ApikeyDebugDO> apikeyDebugDOList = this.baseMapper.selectList(Wrappers.<ApikeyDebugDO>lambdaQuery()
                .eq(ApikeyDebugDO::getKeyName, keyName));
        if(!ObjectUtil.isEmpty(apikeyDebugDOList)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "has Key Name {" + keyName + "}");
        }
        ApikeyVO apikeyVO = new ApikeyVO();
        boolean flag = true;
        while (flag){
            String apikey = RandomUtil.randomString(SysConstant.RANDOM_STRING,36);
            flag = this.checkApiKey(apikey);
            if(!flag){
                String apikeyMD5 = SecureUtil.md5(apikey);
                ApikeyDebugDO apikeyDebugDO = new ApikeyDebugDO();
                apikeyDebugDO.setKeyName(keyName);
                apikeyDebugDO.setApikeyMD5(apikeyMD5);
                apikeyDebugDO.setCreateTime(new Date());
                this.save(apikeyDebugDO);
                BeanUtil.copyProperties(apikeyDebugDO, apikeyVO);
                apikeyVO.setApikey(apikey);
            }
        }
        return apikeyVO;
    }


    /**
     * 根据keyName，删除
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteByKeyNameList(List<String> keyNameList) {
        for(String keyName : keyNameList){
            if(StrUtil.isBlank(keyName)){
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "密钥名称不能为空");
            }
            this.remove(Wrappers.<ApikeyDebugDO>lambdaQuery()
                    .eq(ApikeyDebugDO::getKeyName, keyName));
        }
        return true;
    }


}


