package com.seg.callMaterial.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.callMaterial.entity.BasePvbInfoDO;
import com.seg.callMaterial.entity.MaterialUserDO;
import com.seg.callMaterial.entity.RelPvbUserDO;
import com.seg.callMaterial.mapper.RelPvbUserMapper;
import com.seg.callMaterial.model.dto.BasePvbInfoSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.callMaterial.model.dto.RelPvbUserDTO;
import com.seg.callMaterial.model.dto.RelPvbUserSearchDTO;
import com.seg.callMaterial.model.vo.MaterialUserVO;
import com.seg.callMaterial.model.vo.RelPvbUserVO;
import com.seg.callMaterial.service.BasePvbInfoService;
import com.seg.callMaterial.service.MaterialUserService;
import com.seg.callMaterial.service.RelPvbUserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-03-27
 */
@Service
@DS("callMaterialServer")
public class RelPvbUserServiceImpl extends ServiceImpl<RelPvbUserMapper, RelPvbUserDO> implements RelPvbUserService {

    @Resource
    private BasePvbInfoService basePvbInfoService;
    @Resource
    private RelPvbUserMapper relPvbUserMapper;
    @Resource
    private MaterialUserService materialUserService;
    /**
     * 查询清单
     */
    @Override
    public List<RelPvbUserVO> findList(BasePvbInfoSearchDTO searchDTO) {
        List<BasePvbInfoDO> tempList = basePvbInfoService.list(Wrappers.<BasePvbInfoDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getPvbCode()), BasePvbInfoDO::getPvbCode, searchDTO.getPvbCode())
                .orderByAsc(BasePvbInfoDO::getPvbCode));
        List<RelPvbUserVO> sources = BeanUtil.copyToList(tempList, RelPvbUserVO.class);


        /* 找出关联关系，并按照PVB分组 */
        Set<String> pvbCodes = sources.stream().map(RelPvbUserVO::getPvbCode).collect(Collectors.toSet());
        if(pvbCodes.size() == 0 ){
            return sources;
        }
        List<RelPvbUserDO> rel = this.baseMapper.selectList(Wrappers.<RelPvbUserDO>lambdaQuery().in(RelPvbUserDO::getPvbCode, pvbCodes));
        Map<String, List<RelPvbUserDO>>  RelPvbUserDOmap = rel.stream().collect(Collectors.groupingBy(RelPvbUserDO::getPvbCode));

        /* 用户 */
        Set<String> materialUserIDs = rel.stream().map(RelPvbUserDO::getSystemUserId).collect(Collectors.toSet());
        if(materialUserIDs.size() == 0 ){
            return sources;
        }
        List<MaterialUserDO> materialUserDOList = materialUserService.getBaseMapper().selectList(Wrappers.<MaterialUserDO>lambdaQuery()
                .in(MaterialUserDO::getId, materialUserIDs));
        List<MaterialUserVO> materialUserVOList = BeanUtil.copyToList(materialUserDOList, MaterialUserVO.class);
        Map<String, MaterialUserVO> materialUserVOMap = materialUserVOList.stream().collect(Collectors.toMap(MaterialUserVO::getId, p -> p ));

        /* 添加信息 */
        sources = sources.stream().map(i->{
            //添加用户ids
            String pvbCode = i.getPvbCode();
            List<RelPvbUserDO> relList = RelPvbUserDOmap.get(pvbCode);
            if(ObjectUtil.isEmpty(relList)){
                return i;
            }
            List<String> systemUserIds = relList.stream().map(RelPvbUserDO::getSystemUserId).distinct().collect(Collectors.toList());
            i.setSystemUserIds(systemUserIds);
            //添加用户详细信息
            List<MaterialUserVO> materialUserVOs = new ArrayList<>();
            for (String systemUserId : systemUserIds){
                MaterialUserVO userVO = materialUserVOMap.get(systemUserId);
                if(userVO != null){
                    materialUserVOs.add(userVO);
                }
            }
            i.setMaterialUserVOs(materialUserVOs);
            return i;
        }).collect(Collectors.toList());

        return sources;
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<RelPvbUserVO> findPage(IPageNumDTO iPageNumDTO, BasePvbInfoSearchDTO searchDTO) {
        // 获得PVB基础信息的分页
        IPage<BasePvbInfoDO> temp = basePvbInfoService.page(new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize()),
            Wrappers.<BasePvbInfoDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getPvbCode()), BasePvbInfoDO::getPvbCode, searchDTO.getPvbCode())
                .orderByAsc(BasePvbInfoDO::getPvbCode)
        );
        List<BasePvbInfoDO> tempList = temp.getRecords();
        List<RelPvbUserVO> sources = BeanUtil.copyToList(tempList, RelPvbUserVO.class);

        //构建一个RelPvbUserVO的分页
        IPage<RelPvbUserVO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        page.setRecords(sources);
        page.setTotal(temp.getTotal());
        page.setPages(temp.getPages());


        /* 找出关联关系，并按照PVB分组 */
        Set<String> pvbCodes = sources.stream().map(RelPvbUserVO::getPvbCode).collect(Collectors.toSet());
        if(pvbCodes.size() == 0 ){
            return page;
        }
        List<RelPvbUserDO> rel = this.baseMapper.selectList(Wrappers.<RelPvbUserDO>lambdaQuery().in(RelPvbUserDO::getPvbCode, pvbCodes));
        Map<String, List<RelPvbUserDO>>  RelPvbUserDOmap = rel.stream().collect(Collectors.groupingBy(RelPvbUserDO::getPvbCode));

        /* 用户 */
        Set<String> materialUserIDs = rel.stream().map(RelPvbUserDO::getSystemUserId).collect(Collectors.toSet());
        if(materialUserIDs.size() == 0 ){
            return page;
        }
        List<MaterialUserDO> materialUserDOList = materialUserService.getBaseMapper().selectList(Wrappers.<MaterialUserDO>lambdaQuery()
                .in(MaterialUserDO::getId, materialUserIDs));
        List<MaterialUserVO> materialUserVOList = BeanUtil.copyToList(materialUserDOList, MaterialUserVO.class);
        Map<String, MaterialUserVO> materialUserVOMap = materialUserVOList.stream().collect(Collectors.toMap(MaterialUserVO::getId, p -> p ));

        /* 添加信息 */
        sources = sources.stream().map(i->{
                //添加用户ids
                String pvbCode = i.getPvbCode();
                List<RelPvbUserDO> relList = RelPvbUserDOmap.get(pvbCode);
                if(ObjectUtil.isEmpty(relList)){
                    return i;
                }
                List<String> systemUserIds = relList.stream().map(RelPvbUserDO::getSystemUserId).distinct().collect(Collectors.toList());
                i.setSystemUserIds(systemUserIds);
                //添加用户详细信息
                List<MaterialUserVO> materialUserVOs = new ArrayList<>();
                for (String systemUserId : systemUserIds){
                    MaterialUserVO userVO = materialUserVOMap.get(systemUserId);
                    if(userVO != null){
                        materialUserVOs.add(userVO);
                    }
                }
                i.setMaterialUserVOs(materialUserVOs);
                return i;
            }).collect(Collectors.toList());


        page.setRecords(sources);
        return page;
    }


    /**
     * 批量新增或者更新
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveOrUpdateList(List<RelPvbUserDTO> saveList) {
        for(RelPvbUserDTO relPvbUserDTO: saveList){
            String pvbCode = relPvbUserDTO.getPvbCode();
            List<RelPvbUserDO> saveData = new ArrayList<>();
            List<String> systemUserIds = relPvbUserDTO.getSystemUserIds();
            for(String systemUserId : systemUserIds){
                saveData.add(RelPvbUserDO.builder()
                        .pvbCode(pvbCode)
                        .systemUserId(systemUserId)
                        .build()
                );
                this.remove(Wrappers.<RelPvbUserDO>lambdaQuery().eq(RelPvbUserDO::getPvbCode,pvbCode));
                this.saveBatch(saveData);
            }
        }
        return true;
    }


    public LambdaQueryWrapper<RelPvbUserDO> getQueryWrapper(RelPvbUserSearchDTO searchDTO) {
        return Wrappers.<RelPvbUserDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getId()), RelPvbUserDO::getId, searchDTO.getId())
                .eq(!StrUtil.isBlank(searchDTO.getSystemUserId()), RelPvbUserDO::getSystemUserId, searchDTO.getSystemUserId())
                .eq(!StrUtil.isBlank(searchDTO.getPvbCode()), RelPvbUserDO::getPvbCode, searchDTO.getPvbCode())
                .eq(!StrUtil.isBlank(searchDTO.getLineCode()), RelPvbUserDO::getLineCode, searchDTO.getLineCode())
                .orderByAsc(RelPvbUserDO::getPvbCode);
    }


}


