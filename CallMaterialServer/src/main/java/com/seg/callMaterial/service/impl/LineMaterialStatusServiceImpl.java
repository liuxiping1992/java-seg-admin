package com.seg.callMaterial.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.entity.LineMaterialStatusDO;
import com.seg.exception.ServiceException;
import com.seg.callMaterial.mapper.LineMaterialStatusMapper;
import com.seg.callMaterial.service.LineMaterialStatusService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.callMaterial.model.vo.LineMaterialStatusVO;
import com.seg.callMaterial.model.dto.LineMaterialStatusDTO;
import com.seg.callMaterial.handler.LineMaterialStatusHandler;
import com.seg.callMaterial.model.dto.LineMaterialStatusSearchDTO;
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
 * 产线总成生产状�?服务实现�?
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-03-07
 */
@Service
@DS("callMaterialServer")
public class LineMaterialStatusServiceImpl extends ServiceImpl<LineMaterialStatusMapper, LineMaterialStatusDO> implements LineMaterialStatusService {

    @Resource
    private LineMaterialStatusMapper lineMaterialStatusMapper;

    /**
     * 查询一�?
     */
    @Override
    public LineMaterialStatusVO findOne(LineMaterialStatusSearchDTO searchDTO) {
        LambdaQueryWrapper<LineMaterialStatusDO> qw = getQueryWrapper(searchDTO);
        LineMaterialStatusDO lineMaterialStatusDO = lineMaterialStatusMapper.selectOne(qw);
        //转VO
        LineMaterialStatusVO lineMaterialStatusVO = LineMaterialStatusHandler.copy2LineMaterialStatusVO(lineMaterialStatusDO);
        //这里添加属�?
        return lineMaterialStatusVO;
    }

    @Override
    public LineMaterialStatusVO findOneByLineCode(String lineCode) {
        return this.findOne(LineMaterialStatusSearchDTO.builder().lineCode(lineCode).build());
    }

    /**
     * 查询清单
     */
    @Override
    public List<LineMaterialStatusVO> findList(LineMaterialStatusSearchDTO searchDTO) {
        LambdaQueryWrapper<LineMaterialStatusDO> qw = getQueryWrapper(searchDTO);
        List<LineMaterialStatusDO> lineMaterialStatusDOList = lineMaterialStatusMapper.selectList(qw);
        //转VO
        List<LineMaterialStatusVO> lineMaterialStatusVOList = LineMaterialStatusHandler.copyList2LineMaterialStatusVO(lineMaterialStatusDOList);
        //这里添加属�?
        return lineMaterialStatusVOList;
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<LineMaterialStatusVO> findPage(IPageNumDTO iPageNumDTO, LineMaterialStatusSearchDTO searchDTO) {
        Page<LineMaterialStatusDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<LineMaterialStatusDO> qw = getQueryWrapper(searchDTO);
        IPage<LineMaterialStatusDO> iPageLineMaterialStatusDO = this.page(page, qw);
        return iPageLineMaterialStatusDO.convert(lineMaterialStatusDO -> LineMaterialStatusHandler.copy2LineMaterialStatusVO(lineMaterialStatusDO));
    }


    /**
     * 批量新增或者更�?
     */
    @Override
    public boolean saveOrUpdateList(List<LineMaterialStatusDTO> lineMaterialStatusDTOList) {
        List<LineMaterialStatusDO> lineMaterialStatusDOList = BeanUtil.copyToList(lineMaterialStatusDTOList, LineMaterialStatusDO.class);
        lineMaterialStatusDOList.forEach(i -> {
            /*更新*/
            if (!StrUtil.isBlankIfStr(i.getLineCode())) {
                i.setCreateTime(null);
                i.setUpdateTime(new Date());
                /*新建*/
            } else {
                i.setCreateTime(new Date());
                i.setUpdateTime(new Date());
            }
        });
        return this.saveOrUpdateBatch(lineMaterialStatusDOList);
    }


    /**
     * 根据ids，删�?
     */
    @Override
    public boolean deleteByID(List<String> ids) {
        return this.removeBatchByIds(ids);
    }


    /**
     * Excel导入,mode:insert(新增),covering(覆盖)
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean importExcel(MultipartFile file, String mode) throws IOException {
        InputStream inputStream = file.getInputStream();
        ExcelReader reader = ExcelUtil.getReader(inputStream);
        // 通过 javabean的方式读取Excel内的对象，但是要求表头必须是英文，跟javabean的属性要对应起来
        List<LineMaterialStatusDO> lineMaterialStatusDOList = reader.readAll(LineMaterialStatusDO.class);

        /*新增*/
        if (StrUtil.similar(mode, "insert") == 1) {
            lineMaterialStatusDOList = lineMaterialStatusDOList.stream()
                    .filter(i -> StrUtil.isEmpty(i.getLineCode()))
                    .collect(Collectors.toList());
            lineMaterialStatusDOList.forEach(i -> {
                i.setCreateTime(new Date());
                i.setUpdateTime(new Date());
            });
            if (lineMaterialStatusDOList.isEmpty()) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "新增的数据为空");
            } else {
                return this.saveOrUpdateBatch(lineMaterialStatusDOList);
            }

            /*覆盖*/
        } else if (StrUtil.similar(mode, "covering") == 1) {
            lineMaterialStatusDOList = lineMaterialStatusDOList.stream()
                    .filter(i -> !StrUtil.isEmpty(i.getLineCode()))
                    .collect(Collectors.toList());
            lineMaterialStatusDOList.forEach(i -> {
                i.setUpdateTime(new Date());                              //修改时间
            });
            if (lineMaterialStatusDOList.isEmpty()) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "覆盖数据为空");
            } else {
                return this.saveOrUpdateBatch(lineMaterialStatusDOList);
            }
        } else {
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "模式错误");
        }
    }


    /**
     * Excel导出
     * WEB使用:
     * window.open("http://localhost:5050/callMaterial/lineMaterialStatus/exportExcel")
     */
    @Override
    public void exportExcel(HttpServletResponse response) throws Exception {

        // 从数据库查询出所有的数据
        List<LineMaterialStatusDO> list = this.list();
        // 通过工具类创建writer 写出到磁盘路�?
//        ExcelWriter writer = ExcelUtil.getWriter(filesUploadPath + "/LineMaterialStatus信息.xlsx");
        // 在内存操作，写出到浏览器
        ExcelWriter writer = ExcelUtil.getWriter(true);

        //自定义标题别�?
        writer.addHeaderAlias("lineCode", "产线");
        writer.addHeaderAlias("status", "状�?1.启用生产 2 停止生产");
        writer.addHeaderAlias("material", "产品总成号码");
        writer.addHeaderAlias("dataJsonID", "有效物料看板信息缓存表ID");
        writer.addHeaderAlias("startProduceTime", "开始生产时间");
        writer.addHeaderAlias("stopCalculateTime", "上次计数结束时间");
        writer.addHeaderAlias("version", "版本");
        writer.addHeaderAlias("createTime", "创建时间");
        writer.addHeaderAlias("updateTime", "更新时间");

        // 一次性写出list内的对象到excel，使用默认样式，强制输出标题
        writer.write(list, true);

        // 设置浏览器响应的格式
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode("LineMaterialStatus信息", "UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");

        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        out.close();
        writer.close();
    }


    public LambdaQueryWrapper<LineMaterialStatusDO> getQueryWrapper(LineMaterialStatusSearchDTO searchDTO) {
        return Wrappers.<LineMaterialStatusDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getLineCode()), LineMaterialStatusDO::getLineCode, searchDTO.getLineCode())
                .eq(!ObjectUtil.isEmpty(searchDTO.getStatus()), LineMaterialStatusDO::getStatus, searchDTO.getStatus())
                .eq(!StrUtil.isBlank(searchDTO.getMaterial()), LineMaterialStatusDO::getMaterial, searchDTO.getMaterial())
                .eq(!StrUtil.isBlank(searchDTO.getDataJsonID()), LineMaterialStatusDO::getDataJsonID, searchDTO.getDataJsonID())
                .orderByAsc(LineMaterialStatusDO::getStatus)
                .orderByAsc(LineMaterialStatusDO::getStartProduceTime)
                .orderByAsc(LineMaterialStatusDO::getLineCode)
                ;
    }


}


