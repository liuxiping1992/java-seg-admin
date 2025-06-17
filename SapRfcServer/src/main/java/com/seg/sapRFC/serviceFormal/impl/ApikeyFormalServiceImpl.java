package com.seg.sapRFC.serviceFormal.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.sapRFC.constant.SysConstant;
import com.seg.sapRFC.entity.ApikeyFormalDO;
import com.seg.exception.ServiceException;
import com.seg.sapRFC.mapper.ApikeyFormalMapper;
import com.seg.sapRFC.model.dto.ApikeyDTO;
import com.seg.sapRFC.model.dto.ApikeySearchDTO;
import com.seg.sapRFC.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import com.seg.sapRFC.model.vo.ApikeyVO;
import com.seg.sapRFC.serviceFormal.ApikeyFormalService;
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
public class ApikeyFormalServiceImpl extends ServiceImpl<ApikeyFormalMapper, ApikeyFormalDO> implements ApikeyFormalService {

    @Resource
    private ApikeyFormalMapper apikeyFormalMapper;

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
        ApikeyFormalDO apikeyFormalDO = apikeyFormalMapper.selectOne(Wrappers.<ApikeyFormalDO>lambdaQuery()
                .select(ApikeyFormalDO::getKeyName, ApikeyFormalDO::getCreateTime)
                .eq(ApikeyFormalDO::getApikeyMD5, apikeyMD5));
        return apikeyFormalDO != null;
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
        ApikeyFormalDO apikeyFormalDO = apikeyFormalMapper.selectOne(Wrappers.<ApikeyFormalDO>lambdaQuery()
                .select(ApikeyFormalDO::getKeyName, ApikeyFormalDO::getCreateTime)
                        .eq(ApikeyFormalDO::getApikeyMD5, apikeyMD5));
        return apikeyFormalDO == null ? null : BeanUtil.copyProperties(apikeyFormalDO, ApikeyVO.class);
    }

    @Override
    @SuppressWarnings("unchecked")
    public String findKeyNameByApiKey(String apikey) {
        if(StrUtil.isBlank(apikey)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "API密钥不能为空");
        }
        String apikeyMD5 = SecureUtil.md5(apikey);
        ApikeyFormalDO apikeyFormalDO = apikeyFormalMapper.selectOne(Wrappers.<ApikeyFormalDO>lambdaQuery()
                .select(ApikeyFormalDO::getKeyName, ApikeyFormalDO::getCreateTime)
                .eq(ApikeyFormalDO::getApikeyMD5, apikeyMD5));
        return apikeyFormalDO == null ? null : apikeyFormalDO.getKeyName();
    }

    /**
     * 查询清单
     */
    @Override
    @SuppressWarnings("unchecked")
    public List<ApikeyVO> findList(ApikeySearchDTO searchDTO) {
        List<ApikeyFormalDO> apikeyFormalDOList = this.baseMapper.selectList(
                Wrappers.<ApikeyFormalDO>lambdaQuery()
                        .select(ApikeyFormalDO::getKeyName, ApikeyFormalDO::getCreateTime)
                        .eq(!StrUtil.isBlank(searchDTO.getKeyName()), ApikeyFormalDO::getKeyName, searchDTO.getKeyName())
                        .orderByAsc(ApikeyFormalDO::getKeyName)
        );
        return BeanUtil.copyToList(apikeyFormalDOList, ApikeyVO.class);
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<ApikeyVO> findPage(IPageNumDTO iPageNumDTO, ApikeySearchDTO searchDTO) {
        Page<ApikeyFormalDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        IPage<ApikeyFormalDO> iPageApikeyDO = this.page(page,
                Wrappers.<ApikeyFormalDO>lambdaQuery()
                        .eq(!StrUtil.isBlank(searchDTO.getKeyName()), ApikeyFormalDO::getKeyName, searchDTO.getKeyName())
                        .orderByAsc(ApikeyFormalDO::getKeyName)
        );
        return iPageApikeyDO.convert(apikeyFormalDO -> BeanUtil.copyProperties(apikeyFormalDO, ApikeyVO.class));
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
        List<ApikeyFormalDO> apikeyFormalDOList = this.baseMapper.selectList(Wrappers.<ApikeyFormalDO>lambdaQuery()
                .eq(ApikeyFormalDO::getKeyName, keyName));
        if(!ObjectUtil.isEmpty(apikeyFormalDOList)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "has Key Name {" + keyName + "}");
        }
        ApikeyVO apikeyVO = new ApikeyVO();
        boolean flag = true;
        while (flag){
            String apikey = RandomUtil.randomString(SysConstant.RANDOM_STRING,36);
            flag = this.checkApiKey(apikey);
            if(!flag){
                String apikeyMD5 = SecureUtil.md5(apikey);
                ApikeyFormalDO apikeyFormalDO = new ApikeyFormalDO();
                apikeyFormalDO.setKeyName(keyName);
                apikeyFormalDO.setApikeyMD5(apikeyMD5);
                apikeyFormalDO.setCreateTime(new Date());
                this.save(apikeyFormalDO);
                BeanUtil.copyProperties(apikeyFormalDO, apikeyVO);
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
            this.remove(Wrappers.<ApikeyFormalDO>lambdaQuery()
                    .eq(ApikeyFormalDO::getKeyName, keyName));
        }
        return true;
    }


}


