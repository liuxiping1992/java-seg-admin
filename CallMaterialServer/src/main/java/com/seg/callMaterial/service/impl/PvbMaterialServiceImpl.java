package com.seg.callMaterial.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.entity.PvbMaterialDO;
import com.seg.exception.ServiceException;
import com.seg.callMaterial.feign.sap.FeignSapRfcService;
import com.seg.callMaterial.mapper.PvbMaterialMapper;
import com.seg.callMaterial.service.BomOutDataService;
import com.seg.callMaterial.service.PvbMaterialService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.callMaterial.model.vo.PvbMaterialVO;
import com.seg.callMaterial.model.dto.PvbMaterialDTO;
import com.seg.callMaterial.handler.PvbMaterialHandler;
import com.seg.callMaterial.model.dto.PvbMaterialSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import com.seg.callMaterial.util.TokenUtils;
import com.seg.sapRFC.model.dto.SAPFunctionDto;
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
import java.io.*;
import java.net.URLEncoder;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * PVB中的总成号 服务实现类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-03-22
 */
@Service
@DS("callMaterialServer")
public class PvbMaterialServiceImpl extends ServiceImpl<PvbMaterialMapper, PvbMaterialDO> implements PvbMaterialService {

    @Resource
    private BomOutDataService bomOutDataService;

    @Resource
    private TokenUtils tokenUtils;
    @Resource
    private PvbMaterialMapper pvbMaterialMapper;

    @Resource
    private FeignSapRfcService feignSapRfcService;

    /**
     * 查询一个
     */
    @Override
    public PvbMaterialVO findOne(PvbMaterialSearchDTO searchDTO) {
        LambdaQueryWrapper<PvbMaterialDO> qw = getQueryWrapper(searchDTO);
        PvbMaterialDO pvbMaterialDO = pvbMaterialMapper.selectOne(qw);
        //转VO
        PvbMaterialVO pvbMaterialVO = PvbMaterialHandler.copy2PvbMaterialVO(pvbMaterialDO);
        //这里添加属性
        return pvbMaterialVO;
    }

    /**
     * 查询清单
     */
    @Override
    public List<PvbMaterialVO> findList(PvbMaterialSearchDTO searchDTO) {
        LambdaQueryWrapper<PvbMaterialDO> qw = getQueryWrapper(searchDTO);
        List<PvbMaterialDO> pvbMaterialDOList = pvbMaterialMapper.selectList(qw);
        //转VO
        List<PvbMaterialVO> pvbMaterialVOList = PvbMaterialHandler.copyList2PvbMaterialVO(pvbMaterialDOList);
        //这里添加属性
        return pvbMaterialVOList;
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<PvbMaterialVO> findPage(IPageNumDTO iPageNumDTO, PvbMaterialSearchDTO searchDTO) {
        Page<PvbMaterialDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<PvbMaterialDO> qw = getQueryWrapper(searchDTO);
        IPage<PvbMaterialDO> iPagePvbMaterialDO = this.page(page, qw);
        return iPagePvbMaterialDO.convert(pvbMaterialDO -> PvbMaterialHandler.copy2PvbMaterialVO(pvbMaterialDO));
    }


    /**
     * 批量新增或者更新
     */
    @Override
    public boolean saveOrUpdateList(List<PvbMaterialDTO> pvbMaterialDTOList) {
        List<PvbMaterialDO> pvbMaterialDOList = BeanUtil.copyToList(pvbMaterialDTOList, PvbMaterialDO.class);
        pvbMaterialDOList.forEach(i -> {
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
        return this.saveOrUpdateBatch(pvbMaterialDOList);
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
        List<PvbMaterialDO> pvbMaterialDOList = reader.readAll(PvbMaterialDO.class);

        /*新增*/
        if (StrUtil.similar(mode, "insert") == 1) {
            pvbMaterialDOList = pvbMaterialDOList.stream()
                    .filter(i -> StrUtil.isEmpty(i.getId()))
                    .collect(Collectors.toList());
            pvbMaterialDOList.forEach(i -> {
                i.setCreateTime(new Date());
                i.setUpdateTime(new Date());
            });
            if (pvbMaterialDOList.isEmpty()) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "新增的数据为空");
            } else {
                return this.saveOrUpdateBatch(pvbMaterialDOList);
            }

            /*覆盖*/
        } else if (StrUtil.similar(mode, "covering") == 1) {
            pvbMaterialDOList = pvbMaterialDOList.stream()
                    .filter(i -> !StrUtil.isEmpty(i.getId()))
                    .collect(Collectors.toList());
            pvbMaterialDOList.forEach(i -> {
                i.setUpdateTime(new Date());                              //修改时间
            });
            if (pvbMaterialDOList.isEmpty()) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "覆盖数据为空");
            } else {
                return this.saveOrUpdateBatch(pvbMaterialDOList);
            }
        } else {
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "模式错误");
        }
    }


    /**
     * Excel导出
     * WEB使用:
     * window.open("http://localhost:5050/callMaterial/pvbMaterial/exportExcel")
     */
    @Override
    public void exportExcel(HttpServletResponse response) throws Exception {

        // 从数据库查询出所有的数据
        List<PvbMaterialDO> list = this.list();
        // 通过工具类创建writer 写出到磁盘路径
//        ExcelWriter writer = ExcelUtil.getWriter(filesUploadPath + "/PvbMaterial信息.xlsx");
        // 在内存操作，写出到浏览器
        ExcelWriter writer = ExcelUtil.getWriter(true);

        //自定义标题别名
        writer.addHeaderAlias("id", "id");
        writer.addHeaderAlias("pvbCode", "PVB代码");
        writer.addHeaderAlias("material", "产品总成号码");
        writer.addHeaderAlias("createTime", "创建时间");
        writer.addHeaderAlias("updateTime", "更新时间");

        // 一次性写出list内的对象到excel，使用默认样式，强制输出标题
        writer.write(list, true);

        // 设置浏览器响应的格式
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode("PvbMaterial信息", "UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");

        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        out.close();
        writer.close();
    }

    /**
     * Excel导入BOM
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean importBOM(MultipartFile file, String id) throws IOException {
        PvbMaterialDO tempDO = this.getById(id);
        boolean b = bomOutDataService.importBOM(file, tempDO.getMaterial());
        if(b){
            String lgUserName = tokenUtils.getLoginUserName();
            List<PvbMaterialDO> pvbMaterialDOList = this.list(Wrappers.<PvbMaterialDO>lambdaQuery()
                    .eq(PvbMaterialDO::getMaterial, tempDO.getMaterial()));
            for(PvbMaterialDO pvbMaterialDO : pvbMaterialDOList){
                pvbMaterialDO.setUpBomTime(new Date());
                pvbMaterialDO.setUpBomDes(lgUserName+"手动上传");
                this.updateById(pvbMaterialDO);
            }
            return true;
        }
        return false;
    }

    /** 通过BOM_TRANSFER获得Excel **/
    @Override
    public void exportExcelByBOMTRANSFER_v1(String plant, String material, HttpServletResponse response) throws Exception {
        JSONArray rows = createRowsByBOMTRANSFER_v1(plant,material, true);
        if(ObjectUtil.isEmpty(rows)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, material+"未找到BOM");
        }
        // 在内存操作
        ExcelWriter writer = ExcelUtil.getWriter(true);
        writer.write(rows, true);
        // 设置浏览器响应的格式
        response.setHeader("content-type", "application/octet-stream");
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode(material, "UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");
        //写出到浏览器
        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        out.close();
        writer.close();
    }

    @Override
    public JSONArray createRowsByBOMTRANSFER_v1(String plant, String material, boolean format) {
        /* 获得方法的入参信息 并且整理成表头keyArray */
        JSONArray keyArray = JSONUtil.createArray();
        JSONObject tempObject1 = feignSapRfcService.getAnyFunctionInOut("ZKANBAN_BOM_TRANSFER");
        JSONArray tempArray1 = tempObject1.getByPath("OUTPUT.2",JSONArray.class);
        for(int i = 0;i<tempArray1.size();i++){
            String str =  tempArray1.get(i, String.class);
            String[] strLi = str.split(",");
            if(strLi.length == 11 ){
                String tempStr1 = strLi[0].replaceAll(" ", "");
                String tempStr2 = strLi[10];
                if(format){
                    keyArray.add(JSONUtil.createObj().set(tempStr1, tempStr1+"【"+tempStr2+"】"));
                }else{
                    keyArray.add(JSONUtil.createObj().set(tempStr1, tempStr1));
                }
            }
        }
        /* 执行方法 获得结果数据*/
        JSONObject tempObject2 = feignSapRfcService.doAnyFunction(SAPFunctionDto.builder()
                .functionName("ZKANBAN_BOM_TRANSFER")
                .inputParamMap(MapUtil.builder(new HashMap<String, String>())
                        .put("MATERIAL", material)
                        .put("PLANT", plant)
                        .put("BOM_APPL", "PP01")
                        .build())
                .build());
        JSONArray resultArray = tempObject2.getByPath("ZKANBAN_BOM_TRANSFER.TABLES.ZBOM.item",JSONArray.class);
        if(ObjectUtil.isEmpty(resultArray)){
            return null;
        }
        /* 准备Excel数据 */
        JSONArray rows = JSONUtil.createArray();
        for (int i = 0; i < resultArray.size(); i++) {
            JSONObject iRow = resultArray.get(i, JSONObject.class);
            if(ObjectUtil.isEmpty(iRow)){
                break;
            }
            JSONObject oRow = new JSONObject(new LinkedHashMap<>());
            for (int j = 0; j < keyArray.size(); j++) {
                JSONObject keyJo = keyArray.get(j, JSONObject.class);
                for (String key : keyJo.keySet()) {
                    if(format){
                        String newKey = Convert.toStr(j) + "." +Convert.toStr(keyJo.get(key));
                        oRow.set(newKey, iRow.get(key));
                    }else{
                        String newKey = Convert.toStr(keyJo.get(key));
                        oRow.set(newKey, iRow.get(key));
                    }
                }
            }
            rows.add(oRow);
        }
        return rows;
    }

    /** 通过CS12的BAPI获得Excel */
    @Override
    public void exportExcelByCS12_v1(String plant, String material, HttpServletResponse response) throws Exception {
        JSONArray rows = createRowsByCS12_v1(plant,material, true);
        if(ObjectUtil.isEmpty(rows)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, material+"未找到BOM");
        }
        // 在内存操作
        ExcelWriter writer = ExcelUtil.getWriter(true);
        writer.write(rows, true);
        // 设置浏览器响应的格式
        response.setHeader("content-type", "application/octet-stream");
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode(material, "UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");
        //写出到浏览器
        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        out.close();
        writer.close();
    }

    /** 根据总成号在CS12中获得生产BOM的Rows **/
    @Override
    public  JSONArray createRowsByCS12_v1(String plant, String material, boolean format){
        /* 获得方法的入参信息 并且整理成表头keyArray */
        JSONArray keyArray = JSONUtil.createArray();
        JSONObject tempObject1 = feignSapRfcService.getAnyFunctionInOut("CS_BOM_EXPL_MAT_V2_RFC");
        JSONArray tempArray1 = tempObject1.getByPath("OUTPUT.2",JSONArray.class);
        for(int i = 0;i<tempArray1.size();i++){
            String str =  tempArray1.get(i, String.class);
            String[] strLi = str.split(",");
            if(strLi.length == 11 ){
                String tempStr1 = strLi[0].replaceAll(" ", "");
                String tempStr2 = strLi[10];
                if(format){
                    keyArray.add(JSONUtil.createObj().set(tempStr1, tempStr1+"【"+tempStr2+"】"));
                }else{
                    keyArray.add(JSONUtil.createObj().set(tempStr1, tempStr1));
                }

            }
        }
        /* 执行方法 获得结果数据*/
        JSONObject tempObject2 = feignSapRfcService.doAnyFunction(SAPFunctionDto.builder()
                .functionName("CS_BOM_EXPL_MAT_V2_RFC")
                .inputParamMap(MapUtil.builder(new HashMap<String, String>())
                        .put("MTNRV", material)
                        .put("WERKS", plant)
                        .put("CAPID", "PP01")
                        .put("DATUV", DateUtil.format(new Date(), "yyyyMMdd"))
                        .put("MEHRS", "X")
                        .build())
                .build());
        JSONArray resultArray = tempObject2.getByPath("CS_BOM_EXPL_MAT_V2_RFC.TABLES.STB.item",JSONArray.class);
        if(ObjectUtil.isEmpty(resultArray)){
            return null;
        }
        /* 准备Excel数据 */
        JSONArray rows = JSONUtil.createArray();
        for (int i = 0; i < resultArray.size(); i++) {
            JSONObject iRow = resultArray.get(i, JSONObject.class);
            if(ObjectUtil.isEmpty(iRow)){
                continue;
            }
            JSONObject oRow = new JSONObject(new LinkedHashMap<>());
            for (int j = 0; j < keyArray.size(); j++) {
                JSONObject keyJo = keyArray.get(j, JSONObject.class);
                for (String key : keyJo.keySet()) {
                    if(format){
                        String newKey = Convert.toStr(j) + "." +Convert.toStr(keyJo.get(key));
                        oRow.set(newKey, iRow.get(key));
                    }else{
                        String newKey = Convert.toStr(keyJo.get(key));
                        oRow.set(newKey, iRow.get(key));
                    }
                }
            }
            rows.add(oRow);
        }
        return rows;
    }

    /** 通过CS12的BAPI获得Excel */
    @Override
    public void exportExcelByCS12_v2(String plant, String material, HttpServletResponse response) throws Exception {
        JSONArray rows = createRowsByCS12_v2(plant,material, true);
        if(ObjectUtil.isEmpty(rows)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, material+"未找到BOM");
        }
        // 在内存操作
        ExcelWriter writer = ExcelUtil.getWriter(true);
        writer.write(rows, true);
        // 设置浏览器响应的格式
        response.setHeader("content-type", "application/octet-stream");
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode(material, "UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");
        //写出到浏览器
        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        out.close();
        writer.close();

    }

    /** 根据总成号在CS12中获得生产BOM的Rows **/
    @Override
    public  JSONArray createRowsByCS12_v2(String plant, String material, boolean format){
        JSONObject jsonObject = feignSapRfcService.doAnyFunction(SAPFunctionDto.builder()
                .functionName("CS_BOM_EXPL_MAT_V2_RFC")
                .inputParamMap(MapUtil.builder(new HashMap<String, String>())
                        .put("MTNRV", material)
                        .put("WERKS", plant)
                        .put("CAPID", "PP01")
                        .put("DATUV", DateUtil.format(new Date(), "yyyyMMdd"))
                        .put("MEHRS", "X")
                        .build())
                .build());
        JSONArray jsonArray = jsonObject.getByPath("CS_BOM_EXPL_MAT_V2_RFC.TABLES.STB.item",JSONArray.class);
        if(ObjectUtil.isEmpty(jsonArray)){
            return null;
        }
        // 准备表头
        JSONArray keyArray = JSONUtil.createArray();
        if(format){
            keyArray.add(JSONUtil.createObj().set("INDEX", "INDEX 内部表的行索引"));
            keyArray.add(JSONUtil.createObj().set("TTIDX", "TTIDX 在类别表内的索引"));
            keyArray.add(JSONUtil.createObj().set("STUFE", "STUFE 层次（在多层 BOM 展开中）"));
            keyArray.add(JSONUtil.createObj().set("WERKS", "WERKS 工厂"));
            keyArray.add(JSONUtil.createObj().set("POSNR", "项目号")); //BOM 项目号
            keyArray.add(JSONUtil.createObj().set("IDNRK", "对象标识"));//BOM 组件
            keyArray.add(JSONUtil.createObj().set("OJTXP", "对象描述"));//对象描述(部件)
            keyArray.add(JSONUtil.createObj().set("MENGE", "组件数量"));//组件数量
            keyArray.add(JSONUtil.createObj().set("MEINS", "Un"));//组件计量单位
            keyArray.add(JSONUtil.createObj().set("POSTP", "项目类别"));//项目类别
            keyArray.add(JSONUtil.createObj().set("SOBSL", "SPT"));//特殊采购类型
            keyArray.add(JSONUtil.createObj().set("SANFE", "生产相关"));//标志: 与生产相关项目
            keyArray.add(JSONUtil.createObj().set("SANKA", "成本相关"));//与成本核算相关标志
            keyArray.add(JSONUtil.createObj().set("MMSTA", "物料状态"));//工厂特定的物料状态
        }else{
            keyArray.add(JSONUtil.createObj().set("INDEX", "INDEX"));
            keyArray.add(JSONUtil.createObj().set("TTIDX", "TTIDX"));
            keyArray.add(JSONUtil.createObj().set("STUFE", "STUFE"));
            keyArray.add(JSONUtil.createObj().set("WERKS", "WERKS"));
            keyArray.add(JSONUtil.createObj().set("POSNR", "POSNR"));
            keyArray.add(JSONUtil.createObj().set("IDNRK", "IDNRK"));
            keyArray.add(JSONUtil.createObj().set("OJTXP", "OJTXP"));
            keyArray.add(JSONUtil.createObj().set("MENGE", "MENGE"));
            keyArray.add(JSONUtil.createObj().set("MEINS", "MEINS"));
            keyArray.add(JSONUtil.createObj().set("POSTP", "POSTP"));
            keyArray.add(JSONUtil.createObj().set("SOBSL", "SOBSL"));
            keyArray.add(JSONUtil.createObj().set("SANFE", "SANFE"));
            keyArray.add(JSONUtil.createObj().set("SANKA", "SANKA"));
            keyArray.add(JSONUtil.createObj().set("MMSTA", "MMSTA"));
        }

        // 准备Excel数据
        JSONArray rows = JSONUtil.createArray();
        for (int i = 0; i < jsonArray.size(); i++) {
            JSONObject iRow = jsonArray.get(i, JSONObject.class);
            if(ObjectUtil.isEmpty(iRow)){
                continue;
            }
            JSONObject oRow = new JSONObject(new LinkedHashMap<>());
            for (int j = 0; j < keyArray.size(); j++) {
                JSONObject keyJo = keyArray.get(j, JSONObject.class);
                for (String key : keyJo.keySet()) {
                    if(format){
                        String newKey = Convert.toStr(j) + "." +Convert.toStr(keyJo.get(key));
                        oRow.set(newKey, iRow.get(key));
                    }else{
                        String newKey = Convert.toStr(keyJo.get(key));
                        oRow.set(newKey, iRow.get(key));
                    }
                }
            }
            rows.add(oRow);
        }
        return rows;
    }

    public LambdaQueryWrapper<PvbMaterialDO> getQueryWrapper(PvbMaterialSearchDTO searchDTO) {
        return Wrappers.<PvbMaterialDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getId()), PvbMaterialDO::getId, searchDTO.getId())
                .eq(!StrUtil.isBlank(searchDTO.getPvbCode()), PvbMaterialDO::getPvbCode, searchDTO.getPvbCode())
                .eq(!StrUtil.isBlank(searchDTO.getMaterial()), PvbMaterialDO::getMaterial, searchDTO.getMaterial())
                .between(
                        searchDTO.getStartCreateTime() != null && searchDTO.getEndCreateTime() != null,
                        PvbMaterialDO::getCreateTime, searchDTO.getStartCreateTime(), searchDTO.getEndCreateTime()
                )
                .orderByDesc(PvbMaterialDO::getCreateTime)
                ;
    }


}


