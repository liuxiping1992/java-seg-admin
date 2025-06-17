package com.seg.callMaterial.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.entity.FilterBomDataDO;
import com.seg.exception.ServiceException;
import com.seg.callMaterial.mapper.FilterBomDataMapper;
import com.seg.callMaterial.service.FilterBomDataService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.callMaterial.model.vo.FilterBomDataVO;
import com.seg.callMaterial.model.dto.FilterBomDataDTO;
import com.seg.callMaterial.handler.FilterBomDataHandler;
import com.seg.callMaterial.model.dto.FilterBomDataSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 过滤掉的物料 服务实现类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-24
 */
@Service
@DS("callMaterialServer")
public class FilterBomDataServiceImpl extends ServiceImpl<FilterBomDataMapper, FilterBomDataDO> implements FilterBomDataService {

    @Resource
    private FilterBomDataMapper filterBomDataMapper;

    /**
     * 查询一个
     */
    @Override
    public FilterBomDataVO findOne(FilterBomDataSearchDTO searchDTO){
        LambdaQueryWrapper<FilterBomDataDO> qw = getQueryWrapper(searchDTO);
        FilterBomDataDO filterBomDataDO = filterBomDataMapper.selectOne(qw);
        //转VO
        FilterBomDataVO filterBomDataVO = FilterBomDataHandler.copy2FilterBomDataVO(filterBomDataDO);
        //这里添加属性
        return filterBomDataVO;
    }

    /**
     * 查询清单
     */
    @Override
    public List<FilterBomDataVO> findList(FilterBomDataSearchDTO searchDTO){
        LambdaQueryWrapper<FilterBomDataDO> qw = getQueryWrapper(searchDTO);
        List<FilterBomDataDO> filterBomDataDOList = filterBomDataMapper.selectList(qw);
        //转VO
        List<FilterBomDataVO> filterBomDataVOList = FilterBomDataHandler.copyList2FilterBomDataVO(filterBomDataDOList);
        //这里添加属性
        return filterBomDataVOList;
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<FilterBomDataVO> findPage(IPageNumDTO iPageNumDTO, FilterBomDataSearchDTO searchDTO){
        Page<FilterBomDataDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<FilterBomDataDO> qw = getQueryWrapper(searchDTO);
        IPage<FilterBomDataDO> iPageFilterBomDataDO = this.page(page, qw);
        return iPageFilterBomDataDO.convert(filterBomDataDO -> FilterBomDataHandler.copy2FilterBomDataVO(filterBomDataDO) );
    }


    /**
     * 批量新增或者更新
     */
    @Override
    public boolean saveOrUpdateList(List<FilterBomDataDTO> filterBomDataDTOList){
        List<FilterBomDataDO> filterBomDataDOList = BeanUtil.copyToList(filterBomDataDTOList, FilterBomDataDO.class);
        if(filterBomDataDOList.size()==0){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "没有需要更新或新增的数据！");
        }
        filterBomDataDOList.forEach(i -> {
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
        return this.saveOrUpdateBatch(filterBomDataDOList);
    }


    /**
     * 根据ids，删除
     */
    @Override
    public boolean deleteByID(List<String> ids){
        return this.removeBatchByIds(ids);
    }


    /**
     * Excel导入,mode:insert(新增),covering(覆盖)
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean importExcel(MultipartFile file, String mode) throws IOException{
        InputStream inputStream = file.getInputStream();
        ExcelReader reader = ExcelUtil.getReader(inputStream);
        // 通过 javabean的方式读取Excel内的对象，但是要求表头必须是英文，跟javabean的属性要对应起来
        List<FilterBomDataDO> filterBomDataDOList = reader.readAll(FilterBomDataDO.class);

        /*新增*/
        if (StrUtil.similar(mode, "insert") == 1) {
            filterBomDataDOList = filterBomDataDOList.stream()
                    .filter(i -> StrUtil.isEmpty(i.getId()))
                    .collect(Collectors.toList());
            filterBomDataDOList.forEach(i -> {
                i.setCreateTime(new Date());
                i.setUpdateTime(new Date());
            });
            if (filterBomDataDOList.isEmpty()) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM,"新增的数据为空");
            } else {
                return this.saveOrUpdateBatch(filterBomDataDOList);
            }

            /*覆盖*/
        } else if (StrUtil.similar(mode, "covering") == 1) {
            filterBomDataDOList = filterBomDataDOList.stream()
                    .filter(i -> !StrUtil.isEmpty(i.getId()))
                    .collect(Collectors.toList());
            filterBomDataDOList.forEach(i -> {
                i.setUpdateTime(new Date());                              //修改时间
            });
            if (filterBomDataDOList.isEmpty()) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM,"覆盖数据为空");
            } else {
                return this.saveOrUpdateBatch(filterBomDataDOList);
            }
        } else {
            throw new ServiceException(Result.Status.ERROR_CUSTOM,"模式错误");
        }
    }


    /**
     * Excel导出
     * WEB使用:
     *  window.open("http://localhost:5050/callMaterial/filterBomData/exportExcel")
     */
    @Override
    public void exportExcel(HttpServletResponse response) throws Exception{

        // 从数据库查询出所有的数据
        List<FilterBomDataDO> list = this.list();
        // 通过工具类创建writer 写出到磁盘路径
//        ExcelWriter writer = ExcelUtil.getWriter(filesUploadPath + "/FilterBomData信息.xlsx");
        // 在内存操作，写出到浏览器
        ExcelWriter writer = ExcelUtil.getWriter(true);

        //自定义标题别名
        writer.addHeaderAlias("id", "ID");
        writer.addHeaderAlias("component", "零件号码");
        writer.addHeaderAlias("material", "产品总成号码");
        writer.addHeaderAlias("active", "是否生效");
        writer.addHeaderAlias("createTime", "创建时间");
        writer.addHeaderAlias("updateTime", "更新时间");

        // 一次性写出list内的对象到excel，使用默认样式，强制输出标题
        writer.write(list, true);

        // 设置浏览器响应的格式
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode("FilterBomData信息", "UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");

        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        out.close();
        writer.close();
    }


    public LambdaQueryWrapper<FilterBomDataDO> getQueryWrapper(FilterBomDataSearchDTO searchDTO){
        return Wrappers.<FilterBomDataDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getId()), FilterBomDataDO::getId, searchDTO.getId())
                .like(!StrUtil.isBlank(searchDTO.getMaterial()), FilterBomDataDO::getMaterial, searchDTO.getMaterial())
                .like(!StrUtil.isBlank(searchDTO.getComponent()), FilterBomDataDO::getComponent, searchDTO.getComponent())
                .eq(searchDTO.getActive()!=null, FilterBomDataDO::getActive, searchDTO.getActive())
                .between(
                        searchDTO.getStartCreateTime()!=null&&searchDTO.getEndCreateTime()!=null,
                        FilterBomDataDO::getCreateTime,searchDTO.getStartCreateTime(),searchDTO.getEndCreateTime()
                )
                .orderByDesc(FilterBomDataDO::getCreateTime)
                ;
    }




}


