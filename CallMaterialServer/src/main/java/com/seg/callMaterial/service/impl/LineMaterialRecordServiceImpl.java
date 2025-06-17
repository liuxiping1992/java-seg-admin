package com.seg.callMaterial.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.callMaterial.entity.LineMaterialRecordDO;
import com.seg.exception.ServiceException;
import com.seg.callMaterial.handler.LineMaterialRecordHandler;
import com.seg.callMaterial.mapper.LineMaterialRecordMapper;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.callMaterial.model.dto.LineMaterialRecordDTO;
import com.seg.callMaterial.model.dto.LineMaterialRecordSearchDTO;
import com.seg.model.response.Result;
import com.seg.callMaterial.model.vo.LineMaterialRecordVO;
import com.seg.callMaterial.service.LineMaterialRecordService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-02-28
 */
@Service
@DS("callMaterialServer")
public class LineMaterialRecordServiceImpl extends ServiceImpl<LineMaterialRecordMapper, LineMaterialRecordDO> implements LineMaterialRecordService {

    @Resource
    private LineMaterialRecordMapper lineMaterialRecordMapper;

    /**
     * 查询一个
     */
    @Override
    public LineMaterialRecordVO findOne(LineMaterialRecordSearchDTO searchDTO) {
        LambdaQueryWrapper<LineMaterialRecordDO> qw = getQueryWrapper(searchDTO);
        LineMaterialRecordDO lineMaterialRecordDO = lineMaterialRecordMapper.selectOne(qw);
        //转VO
        LineMaterialRecordVO lineMaterialRecordVO = LineMaterialRecordHandler.copy2LineMaterialRecordVO(lineMaterialRecordDO);
        //这里添加属性
        return lineMaterialRecordVO;
    }

    /**
     * 查询清单
     */
    @Override
    public List<LineMaterialRecordVO> findList(LineMaterialRecordSearchDTO searchDTO) {
        LambdaQueryWrapper<LineMaterialRecordDO> qw = getQueryWrapper(searchDTO);
        List<LineMaterialRecordDO> lineMaterialRecordDOList = lineMaterialRecordMapper.selectList(qw);
        //转VO
        List<LineMaterialRecordVO> lineMaterialRecordVOList = LineMaterialRecordHandler.copyList2LineMaterialRecordVO(lineMaterialRecordDOList);
        //这里添加属性
        return lineMaterialRecordVOList;
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<LineMaterialRecordVO> findPage(IPageNumDTO iPageNumDTO, LineMaterialRecordSearchDTO searchDTO) {
        Page<LineMaterialRecordDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<LineMaterialRecordDO> qw = getQueryWrapper(searchDTO);
        IPage<LineMaterialRecordDO> iPageLineMaterialRecordDO = this.page(page, qw);
        return iPageLineMaterialRecordDO.convert(lineMaterialRecordDO -> LineMaterialRecordHandler.copy2LineMaterialRecordVO(lineMaterialRecordDO));
    }


    /**
     * 批量新增或者更新
     */
    @Override
    public boolean saveOrUpdateList(List<LineMaterialRecordDTO> lineMaterialRecordDTOList) {
        List<LineMaterialRecordDO> lineMaterialRecordDOList = BeanUtil.copyToList(lineMaterialRecordDTOList, LineMaterialRecordDO.class);
        lineMaterialRecordDOList.forEach(i -> i.setUpdateTime(new Date()));
        return this.saveOrUpdateBatch(lineMaterialRecordDOList);
    }


    /**
     * 根据ids，删除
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
        List<LineMaterialRecordDO> lineMaterialRecordDOList = reader.readAll(LineMaterialRecordDO.class);
        if (lineMaterialRecordDOList.isEmpty()) {
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "新增的数据为空");
        } else {
            return this.saveOrUpdateBatch(lineMaterialRecordDOList);
        }
    }


    /**
     * Excel导出
     * WEB使用:
     * window.open("http://localhost:5050/callMaterial/lineMaterialRecord/exportExcel")
     */
    @Override
    public void exportExcel(HttpServletResponse response) throws Exception {

        // 从数据库查询出所有的数据
        List<LineMaterialRecordDO> list = this.list();
        // 通过工具类创建writer 写出到磁盘路径
//        ExcelWriter writer = ExcelUtil.getWriter(filesUploadPath + "/LineMaterialRecord信息.xlsx");
        // 在内存操作，写出到浏览器
        ExcelWriter writer = ExcelUtil.getWriter(true);

        //自定义标题别名
        writer.addHeaderAlias("lineCode", "产线	产线");
        writer.addHeaderAlias("material", "产品总成号码");
        writer.addHeaderAlias("lastMaterial", "上一个产品总成号码");
        writer.addHeaderAlias("updateTime", "更新时间");

        // 一次性写出list内的对象到excel，使用默认样式，强制输出标题
        writer.write(list, true);

        // 设置浏览器响应的格式
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode("LineMaterialRecord信息", "UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");

        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        out.close();
        writer.close();
    }


    public LambdaQueryWrapper<LineMaterialRecordDO> getQueryWrapper(LineMaterialRecordSearchDTO searchDTO) {
        return Wrappers.<LineMaterialRecordDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getId()), LineMaterialRecordDO::getId, searchDTO.getId())
                .eq(!StrUtil.isBlank(searchDTO.getLineCode()), LineMaterialRecordDO::getLineCode, searchDTO.getLineCode())
                .eq(!StrUtil.isBlank(searchDTO.getMaterial()), LineMaterialRecordDO::getMaterial, searchDTO.getMaterial())
                .orderByDesc(LineMaterialRecordDO::getUpdateTime);
    }


}


