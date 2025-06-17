package com.seg.callMaterial.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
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
import com.seg.callMaterial.entity.BasePvbInfoDO;
import com.seg.callMaterial.entity.RelPvbUserDO;
import com.seg.exception.ServiceException;
import com.seg.callMaterial.handler.BasePvbInfoHandler;
import com.seg.callMaterial.mapper.BasePvbInfoMapper;
import com.seg.callMaterial.mapper.RelPvbUserMapper;
import com.seg.callMaterial.model.dto.BasePvbInfoDTO;
import com.seg.callMaterial.model.dto.BasePvbInfoSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.callMaterial.model.dto.PvbMaterialSearchDTO;
import com.seg.model.response.Result;
import com.seg.callMaterial.model.vo.BasePvbInfoVO;
import com.seg.callMaterial.model.vo.PvbMaterialVO;
import com.seg.callMaterial.model.vo.ValueLablelVO;
import com.seg.callMaterial.service.BasePvbInfoService;
import com.seg.callMaterial.service.PvbMaterialService;
import com.seg.callMaterial.util.TokenUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * PVB基础信息 服务实现类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-25
 */
@Service
@DS("callMaterialServer")
public class BasePvbInfoServiceImpl extends ServiceImpl<BasePvbInfoMapper, BasePvbInfoDO> implements BasePvbInfoService {

    @Resource
    private BasePvbInfoMapper basePvbInfoMapper;
    @Resource
    private PvbMaterialService pvbMaterialService;
    @Resource
    private RelPvbUserMapper relPvbUserMapper;

    @Autowired
    private TokenUtils tokenUtils;

    /**
     * 查询一个
     */
    @Override
    public BasePvbInfoVO findOne(BasePvbInfoSearchDTO searchDTO) {
        LambdaQueryWrapper<BasePvbInfoDO> qw = getQueryWrapper(searchDTO);
        BasePvbInfoDO basePvbInfoDO = basePvbInfoMapper.selectOne(qw);
        //转VO
        BasePvbInfoVO basePvbInfoVO = BasePvbInfoHandler.copy2BasePvbInfoVO(basePvbInfoDO);
        //这里添加属性
        return basePvbInfoVO;
    }

    /**
     * 查询清单
     */
    @Override
    public List<BasePvbInfoVO> findList(BasePvbInfoSearchDTO searchDTO) {
        LambdaQueryWrapper<BasePvbInfoDO> qw = getQueryWrapper(searchDTO);
        List<BasePvbInfoDO> basePvbInfoDOList = basePvbInfoMapper.selectList(qw);
        //转VO
        List<BasePvbInfoVO> basePvbInfoVOList = BasePvbInfoHandler.copyList2BasePvbInfoVO(basePvbInfoDOList);
        //这里添加属性
        return basePvbInfoVOList;
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<BasePvbInfoVO> findPage(IPageNumDTO iPageNumDTO, BasePvbInfoSearchDTO searchDTO) {
        Page<BasePvbInfoDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<BasePvbInfoDO> qw = getQueryWrapper(searchDTO);
        IPage<BasePvbInfoDO> iPageBasePvbInfoDO = this.page(page, qw);
        return iPageBasePvbInfoDO.convert(basePvbInfoDO -> BasePvbInfoHandler.copy2BasePvbInfoVO(basePvbInfoDO));
    }


    /**
     * 批量新增或者更新
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveOrUpdateList(List<BasePvbInfoDTO> basePvbInfoDTOList) {
        List<BasePvbInfoDO> basePvbInfoDOList = BeanUtil.copyToList(basePvbInfoDTOList, BasePvbInfoDO.class);
        if (basePvbInfoDOList.size() == 0) {
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "没有需要更新或新增的数据！");
        }
        return this.saveOrUpdateBatch(basePvbInfoDOList);
    }


    /**
     * 根据PVB代码删除
     */
    @Override
    public int deleteByPvbCode(List<String> pvbCodes) {
        LambdaQueryWrapper<BasePvbInfoDO> qw = Wrappers.<BasePvbInfoDO>lambdaQuery()
                .in(BasePvbInfoDO::getPvbCode, pvbCodes);
        return basePvbInfoMapper.delete(qw);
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
        List<BasePvbInfoDO> basePvbInfoDOList = reader.readAll(BasePvbInfoDO.class);

        /*新增*/
        if (StrUtil.similar(mode, "insert") == 1) {
            try {
                this.saveBatch(basePvbInfoDOList);
            } catch (Exception e) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "新增时，数据源错误！请确认数据源！");
            }
            /*覆盖*/
        } else if (StrUtil.similar(mode, "covering") == 1) {
            try {
                this.updateBatchById(basePvbInfoDOList);
            } catch (Exception e) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "更新时，数据源错误！请确认数据源！");
            }
        } else {
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "模式错误");
        }
        return true;
    }


    /**
     * Excel导出
     * WEB使用:
     * window.open("http://localhost:5050/callMaterial/basePvbInfo/exportExcel")
     */
    @Override
    public void exportExcel(HttpServletResponse response) throws Exception {

        // 从数据库查询出所有的数据
        List<BasePvbInfoDO> list = this.list();
        // 通过工具类创建writer 写出到磁盘路径
//        ExcelWriter writer = ExcelUtil.getWriter(filesUploadPath + "/BasePvbInfo信息.xlsx");
        // 在内存操作，写出到浏览器
        ExcelWriter writer = ExcelUtil.getWriter(true);

        //自定义标题别名
        writer.addHeaderAlias("pvbCode", "PVB代码");
        writer.addHeaderAlias("lineCode", "产线代码");

        // 一次性写出list内的对象到excel，使用默认样式，强制输出标题
        writer.write(list, true);

        // 设置浏览器响应的格式
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode("BasePvbInfo信息", "UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");

        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        out.close();
        writer.close();
    }

    /**
     * 获得LineCode的ValueLablel
     */
    @Override
    public List<ValueLablelVO> getLineCodeLabelVO() {
        List<ValueLablelVO> lineCodeLable = new ArrayList<>();
        List<BasePvbInfoDO> list = this.list();
        Map<String, List<BasePvbInfoDO>> map_list = list.stream().collect(Collectors.groupingBy(BasePvbInfoDO::getLineCode));
        for (Map.Entry<String, List<BasePvbInfoDO>> entry : map_list.entrySet()) {
            //String key = entry.getKey();
            List<BasePvbInfoDO> pvbInfoDO = entry.getValue();
            String lineCode = pvbInfoDO.get(0).getLineCode();
            lineCodeLable.add(ValueLablelVO.builder().label(lineCode).value(lineCode).build());
        }
        return lineCodeLable.stream().sorted(Comparator.comparing(ValueLablelVO::getLabel)).collect(Collectors.toList());
    }

    /**
     * 通过LoginUserId获得LineCode的ValueLablel
     */
    @Override
    public List<ValueLablelVO> getLineCodeLablelVOByLoginUserId() {
        String userId = tokenUtils.getLoginUserId();
        if (userId == null) {
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "未找到登录用户");
        }

        List<RelPvbUserDO> relPvbUserDOList = relPvbUserMapper.selectList(Wrappers.<RelPvbUserDO>lambdaQuery()
                .eq(RelPvbUserDO::getSystemUserId, userId)
                .orderByAsc(RelPvbUserDO::getPvbCode));

        List<ValueLablelVO> lineCodeLable = new ArrayList<>();

        if (!CollectionUtil.isEmpty(relPvbUserDOList)) {
            List<String> pvbCodeList = relPvbUserDOList.stream().map(RelPvbUserDO::getPvbCode).collect(Collectors.toList());
            List<BasePvbInfoDO> list = basePvbInfoMapper.selectList(Wrappers.<BasePvbInfoDO>lambdaQuery()
                    .in(BasePvbInfoDO::getPvbCode, pvbCodeList));

            Map<String, List<BasePvbInfoDO>> map_list = list.stream().collect(Collectors.groupingBy(BasePvbInfoDO::getLineCode));
            for (Map.Entry<String, List<BasePvbInfoDO>> entry : map_list.entrySet()) {
                //String key = entry.getKey();
                List<BasePvbInfoDO> pvbInfoDOs = entry.getValue();
                for (BasePvbInfoDO pvbInfoDO : pvbInfoDOs) {
                    String lineCode = pvbInfoDO.getLineCode();
                    lineCodeLable.add(ValueLablelVO.builder().label(lineCode).value(lineCode).build());
                }
            }
        }
        return lineCodeLable;
    }

    /**
     * 获得PvbCode的ValueLablel
     */
    @Override
    public List<ValueLablelVO> getPvbCodeLabelVO() {
        List<ValueLablelVO> pvbCodeLable = new ArrayList<>();
        List<BasePvbInfoDO> list = this.list();
        for (BasePvbInfoDO entry : list) {
            String pvbCode = entry.getPvbCode();
            pvbCodeLable.add(ValueLablelVO.builder().label(pvbCode).value(pvbCode).build());
        }
        return pvbCodeLable.stream().sorted(Comparator.comparing(ValueLablelVO::getLabel)).collect(Collectors.toList());
    }

    /**
     * 获得产线和总成的ValueLablel
     */
    @Override
    public List<ValueLablelVO> getLineCodeMaterialLabelVO() {
        String userId = tokenUtils.getLoginUserId();
        if (userId == null) {
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "未找到登录用户");
        }

        List<ValueLablelVO> lineCodeLabel = new ArrayList<>();

        List<RelPvbUserDO> relPvbUserDOList = relPvbUserMapper.selectList(Wrappers.<RelPvbUserDO>lambdaQuery()
                .eq(RelPvbUserDO::getSystemUserId, userId)
                .orderByAsc(RelPvbUserDO::getPvbCode));

        if (!CollectionUtil.isEmpty(relPvbUserDOList)) {
            List<String> pvbCodeList = relPvbUserDOList.stream().map(RelPvbUserDO::getPvbCode).collect(Collectors.toList());
            List<BasePvbInfoDO> list = basePvbInfoMapper.selectList(Wrappers.<BasePvbInfoDO>lambdaQuery()
                    .in(BasePvbInfoDO::getPvbCode, pvbCodeList));
            Map<String, List<BasePvbInfoDO>> map_list = list.stream().collect(Collectors.groupingBy(BasePvbInfoDO::getLineCode));
            for (Map.Entry<String, List<BasePvbInfoDO>> entry : map_list.entrySet()) {
                //String key = entry.getKey();
                List<BasePvbInfoDO> pvbInfoDOs = entry.getValue();
                for (BasePvbInfoDO pvbInfoDO : pvbInfoDOs) {
                    String lineCode = pvbInfoDO.getLineCode();
                    String pvbCode = pvbInfoDO.getPvbCode();

                    List<PvbMaterialVO> pvbMaterialVOs = pvbMaterialService.findList(PvbMaterialSearchDTO.builder().pvbCode(pvbCode).build());
                    List<ValueLablelVO> children = new ArrayList<>();
                    for (PvbMaterialVO pvbMaterialVO : pvbMaterialVOs) {
                        String material = pvbMaterialVO.getMaterial();
                        children.add(ValueLablelVO.builder().label(material).value(material).children(null).build());
                    }
                    lineCodeLabel.add(ValueLablelVO.builder().label(lineCode).value(lineCode).children(children).build());
                }
            }
        }
        return lineCodeLabel.stream().sorted(Comparator.comparing(ValueLablelVO::getLabel)).collect(Collectors.toList());
    }

    /**
     * ByLineCode获得产线和总成的ValueLablel
     */
    @Override
    public List<ValueLablelVO> getLineCodeMaterialLableVOByLineCode(String lineCode) {
        List<ValueLablelVO> valueLablelVOS = this.getLineCodeMaterialLabelVO();
        return valueLablelVOS.stream()
                .filter(i->i.getLabel().equalsIgnoreCase(lineCode))
                .collect(Collectors.toList());
    }

    @Override
    public List<ValueLablelVO> getShiftLineCodeMaterialLabelVO() {
        String userId = tokenUtils.getLoginUserId();
        if (userId == null) {
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "未找到登录用户");
        }

        List<RelPvbUserDO> relPvbUserDOList = relPvbUserMapper.selectList(Wrappers.<RelPvbUserDO>lambdaQuery()
                .eq(RelPvbUserDO::getSystemUserId, userId)
                .orderByAsc(RelPvbUserDO::getPvbCode));

        List<ValueLablelVO> lineCodeMaterialLabel = new ArrayList<>();

        if (!CollectionUtil.isEmpty(relPvbUserDOList)) {
            List<String> pvbCodeList = relPvbUserDOList.stream().map(RelPvbUserDO::getPvbCode).collect(Collectors.toList());
            List<BasePvbInfoDO> list = basePvbInfoMapper.selectList(Wrappers.<BasePvbInfoDO>lambdaQuery()
                    .in(BasePvbInfoDO::getPvbCode, pvbCodeList));

            Map<String, List<BasePvbInfoDO>> map_list = list.stream().collect(Collectors.groupingBy(BasePvbInfoDO::getLineCode));
            for (Map.Entry<String, List<BasePvbInfoDO>> entry : map_list.entrySet()) {
                //String key = entry.getKey();
                List<BasePvbInfoDO> pvbInfoDOs = entry.getValue();
                for (BasePvbInfoDO pvbInfoDO : pvbInfoDOs) {
                    String lineCode = pvbInfoDO.getLineCode();
                    String pvbCode = pvbInfoDO.getPvbCode();

                    List<PvbMaterialVO> pvbMaterialVOs = pvbMaterialService.findList(PvbMaterialSearchDTO.builder().pvbCode(pvbCode).build());
                    List<ValueLablelVO> children = new ArrayList<>();
                    for (PvbMaterialVO pvbMaterialVO : pvbMaterialVOs) {
                        String material = pvbMaterialVO.getMaterial();
                        children.add(ValueLablelVO.builder().label(material).value(material).children(null).build());
                    }
                    lineCodeMaterialLabel.add(ValueLablelVO.builder().label(lineCode).value(lineCode).children(children).build());
                }
            }
        }
        return lineCodeMaterialLabel;
    }


    public LambdaQueryWrapper<BasePvbInfoDO> getQueryWrapper(BasePvbInfoSearchDTO searchDTO) {
        return Wrappers.<BasePvbInfoDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getPvbCode()), BasePvbInfoDO::getPvbCode, searchDTO.getPvbCode())
                .eq(!StrUtil.isBlank(searchDTO.getLineCode()), BasePvbInfoDO::getLineCode, searchDTO.getLineCode())
                .orderByAsc(BasePvbInfoDO::getPvbCode)
                ;
    }


}


