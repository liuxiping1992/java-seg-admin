package com.seg.callMaterial.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.config.CalculationConfig;
import com.seg.callMaterial.entity.BomOutDataDO;
import com.seg.callMaterial.entity.PvbMaterialDO;
import com.seg.exception.ServiceException;
import com.seg.callMaterial.feign.sap.FeignSapRfcService;
import com.seg.callMaterial.mapper.*;
import com.seg.callMaterial.model.dto.*;
import com.seg.model.response.Result;
import com.seg.callMaterial.service.BomOutDataService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.callMaterial.model.vo.BomOutDataVO;
import com.seg.callMaterial.handler.BomOutDataHandler;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.seg.callMaterial.service.PvbMaterialService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 整理后的生产bom 服务实现类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-24
 */
@Service
@DS("callMaterialServer")
public class BomOutDataServiceImpl extends ServiceImpl<BomOutDataMapper, BomOutDataDO> implements BomOutDataService {

    @Resource
    private CalculationConfig calculationConfig;

    @Resource
    private BomOutDataMapper bomOutDataMapper;
    @Resource
    private PvbMaterialService pvbMaterialService;

    @Resource
    private FeignSapRfcService feignSapRfcService;

    private static final Logger sapRfcLogger = LoggerFactory.getLogger("SAP_RFC_LOGGER");

    /**
     * 查询一个
     */
    @Override
    public BomOutDataVO findOne(BomOutDataSearchDTO searchDTO) {
        LambdaQueryWrapper<BomOutDataDO> qw = getQueryWrapper(searchDTO);
        BomOutDataDO bomOutDataDO = bomOutDataMapper.selectOne(qw);
        //转VO
        BomOutDataVO bomOutDataVO = BomOutDataHandler.copy2BomOutDataVO(bomOutDataDO);
        //这里添加属性
        return bomOutDataVO;
    }

    /**
     * 查询清单
     */
    @Override
    public List<BomOutDataVO> findList(BomOutDataSearchDTO searchDTO) {
        LambdaQueryWrapper<BomOutDataDO> qw = getQueryWrapper(searchDTO);
        List<BomOutDataDO> bomOutDataDOList = bomOutDataMapper.selectList(qw);
        //转VO
        List<BomOutDataVO> bomOutDataVOList = BomOutDataHandler.copyList2BomOutDataVO(bomOutDataDOList);
        //这里添加属性
        return bomOutDataVOList;
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<BomOutDataVO> findPage(IPageNumDTO iPageNumDTO, BomOutDataSearchDTO searchDTO) {
        Page<BomOutDataDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<BomOutDataDO> qw = getQueryWrapper(searchDTO);
        this.page(page, qw);
        List<BomOutDataVO> records = BomOutDataHandler.copyList2BomOutDataVO(page.getRecords());
        IPage<BomOutDataVO> iPage = new Page<>(page.getCurrent(), page.getSize(), page.getTotal());
        iPage.setRecords(records);
        return iPage;
    }


    /**
     * 批量新增
     */
    @Override
    public boolean saveList(List<BomOutDataDTO> bomOutDataDTOList) {
        List<BomOutDataDO> bomOutDataDOList = BeanUtil.copyToList(bomOutDataDTOList, BomOutDataDO.class);
        if(bomOutDataDOList.size()==0){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "没有需要更新的数据！");
        }
        return this.saveBatch(bomOutDataDOList);
    }


    /**
     * Excel导出
     * WEB使用:
     *  window.open("http://localhost:5050/callMaterial/bomOutData/exportExcel")
     */
    @Override
    public void exportExcel(HttpServletResponse response) throws Exception{

        // 从数据库查询出所有的数据
        List<BomOutDataDO> list = this.list();
        // 通过工具类创建writer 写出到磁盘路径
//        ExcelWriter writer = ExcelUtil.getWriter(filesUploadPath + "/BomOutData信息.xlsx");
        // 在内存操作，写出到浏览器
        ExcelWriter writer = ExcelUtil.getWriter(true);

        //自定义标题别名
        writer.addHeaderAlias("material", "产品总成号码");
        writer.addHeaderAlias("plant", "工厂代码");
        writer.addHeaderAlias("quantity", "数量");
        writer.addHeaderAlias("units", "单位");
        writer.addHeaderAlias("component", "零件号码");

        // 一次性写出list内的对象到excel，使用默认样式，强制输出标题
        writer.write(list, true);

        // 设置浏览器响应的格式
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode("BomOutData信息", "UTF-8");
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
    public boolean importBOM(MultipartFile file, String material) throws IOException {
        InputStream inputStream = file.getInputStream();
        ExcelReader reader = ExcelUtil.getReader(inputStream);
        // 通过 javabean的方式读取Excel内的对象，但是要求表头必须是英文，跟javabean的属性要对应起来
        List<BomOutDataDO> bomOutDataDTOList = reader.readAll(BomOutDataDO.class);

        List<BomOutDataDO> saveData = new ArrayList<>();
        boolean flag = false;
        for(BomOutDataDO bomOutDataDTO: bomOutDataDTOList){
            String bom_material = bomOutDataDTO.getMaterial();
            String bom_component = bomOutDataDTO.getComponent();
            String bom_units = bomOutDataDTO.getUnits();
            //Double bom_quantity = bomOutDataDTO.getQuantity();


            if(bom_material != material ){
                // DOTO 数据错误
            }


            if(StrUtil.isBlank(bom_material) || bom_material.length() != 10){
                flag = true;
            }
            if(StrUtil.isBlank(bom_component) || bom_component.length() != 10){
                flag = true;
            }
            if(StrUtil.isBlank(bom_units)){
                flag = true;
            }
            if(flag){
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "数据不正确！");
            }
            bomOutDataDTO.setPlant("2571");
            saveData.add(bomOutDataDTO);
        }
        this.deleteMaterial(material);
        this.saveBatch(saveData);
        return true;
    }


    public LambdaQueryWrapper<BomOutDataDO> getQueryWrapper(BomOutDataSearchDTO searchDTO) {
        return Wrappers.<BomOutDataDO>lambdaQuery()
                .like(!StrUtil.isBlank(searchDTO.getMaterial()), BomOutDataDO::getMaterial, searchDTO.getMaterial())
                .eq(!StrUtil.isBlank(searchDTO.getPlant()), BomOutDataDO::getPlant, searchDTO.getPlant())
                .eq(!StrUtil.isBlank(searchDTO.getUnits()), BomOutDataDO::getUnits, searchDTO.getUnits())
                .like(!StrUtil.isBlank(searchDTO.getComponent()), BomOutDataDO::getComponent, searchDTO.getComponent())
                .orderByAsc(BomOutDataDO::getMaterial)
                .orderByAsc(BomOutDataDO::getComponent);
    }



    /*重新获取BOM数据，并更新到DB中*/
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean regainDB() {
        List<PvbMaterialDO>  pvbMaterialDOList = pvbMaterialService.list();
        List<String> materialList = pvbMaterialDOList.stream().map(PvbMaterialDO::getMaterial).distinct().collect(Collectors.toList());
        for(String material: materialList){
            material = material.replaceAll("\\.","");
            sapRfcLogger.info("-{}-开始同步",material);
            //List<BomOutDataDO> bomOutDataDOList = this.getBOMBySAP(material);
            List<BomOutDataDO> bomOutDataDOList = this.getBOMByCS12_v2(material);
            if(!ObjectUtil.isEmpty(bomOutDataDOList)){
                this.deleteMaterial(material);
                this.saveBatch(bomOutDataDOList);
                sapRfcLogger.info("-{}-同步完成",material);
            }
            Date d = new Date();
            List<PvbMaterialDO> tempList = pvbMaterialService.list(Wrappers.<PvbMaterialDO>lambdaQuery()
                .eq(PvbMaterialDO::getMaterial, material));
            for (PvbMaterialDO pvbMaterialDO : tempList){
                pvbMaterialDO.setUpBomTime(d);
                pvbMaterialDO.setUpBomDes("自动获取BOM");
                pvbMaterialService.updateById(pvbMaterialDO);
            }
        }
        return true;
    }


    /*删除所有数据
    private void deleteAll(){
        LambdaQueryWrapper<BomOutDataDO> lqw = new LambdaQueryWrapper<>();
        lqw.isNotNull( BomOutDataDO::getMaterial);
        int delInt = bomOutDataMapper.delete(lqw);
    }*/

    private void deleteMaterial(String material){
        if(!StrUtil.isBlank(material)){
            this.getBaseMapper().delete(Wrappers.<BomOutDataDO>lambdaQuery()
                    .eq(BomOutDataDO::getMaterial, material));
        }
    }

    /*
    private List<BomOutDataDO> getBOMBySAP(String material){
        JSONArray jsonArray = pvbMaterialService.createRowsByBOMTRANSFER_v1(calculationConfig.getPlantCode(), material, false);
        if(ObjectUtil.isEmpty(jsonArray)){
            sapRfcLogger.warn(material+"未找到BOM");
        }
        sapRfcLogger.info("-{}-sap获取完成",material);
        JSONArray zBom = jsonArray.getByPath("ZKANBAN_BOM_TRANSFER.TABLES.ZBOM.item", JSONArray.class);
        List<SAPZBOMDTO> zBomList = JSONUtil.toList(zBom, SAPZBOMDTO.class);

        List<BomOutDataDO> bomOutDataDOList = new ArrayList<>();
        zBomList.forEach(i->{
            String tempComponent = i.getIDNRK();
            String tempQuantity = i.getMNGKO();
            if( !StrUtil.isBlank(tempComponent) && !StrUtil.isBlank(tempQuantity) ){
                String component = StrUtil.fillBefore(tempComponent, '0', 10);
                Double quantity = Convert.toDouble(tempQuantity, 0.0);
                if(quantity != 0 ){
                    bomOutDataDOList.add(
                            BomOutDataDO.builder()
                                    .material(i.getMATNR())
                                    .plant(calculationConfig.getPlantCode())
                                    .quantity(quantity)
                                    .units(i.getMEINS())
                                    .component(component)
                                    .build());
                }else {
                    sapRfcLogger.warn("拉取sap的BOM,quantity为0。material={}, component={}", material, tempComponent);
                }
            }else{
                sapRfcLogger.warn("拉取sap的BOM,数据不合规。material={}, component={}, quantity={} ", material, tempComponent, tempQuantity);
            }

        });
        return bomOutDataDOList;
    }
    */


    public List<BomOutDataDO> getBOMByCS12_v2(String material){
        JSONArray jsonArray = pvbMaterialService.createRowsByCS12_v2(calculationConfig.getPlantCode(), material, false);
        if(ObjectUtil.isEmpty(jsonArray)){
            sapRfcLogger.warn(material+"未找到BOM");
            return new ArrayList<>();
        }
        sapRfcLogger.info("-{}-sap获取完成",material);
        List<SAPCS12BOMDTO> cs12BomList = JSONUtil.toList(jsonArray, SAPCS12BOMDTO.class);

        cs12BomList = cs12BomList.stream().filter(row->{
            return row.getMMSTA().equals("40") && row.getSANFE().equals("X") && !row.getSOBSL().equals("50");
        }).sorted(Comparator.comparing(SAPCS12BOMDTO::getINDEX)).collect(Collectors.toList());

        List<BomOutDataDO> bomOutDataDOList = new ArrayList<>();
        cs12BomList.forEach(i->{
            String tempComponent = i.getIDNRK();
            String tempQuantity = i.getMENGE();
            if( !StrUtil.isBlank(tempComponent) && !StrUtil.isBlank(tempQuantity) ){
                String component = StrUtil.fillBefore(tempComponent, '0', 10);
                Double quantity = Convert.toDouble(tempQuantity, 0.0);
                if(quantity != 0 ){
                    bomOutDataDOList.add(
                            BomOutDataDO.builder()
                                    .material(material)
                                    .plant(calculationConfig.getPlantCode())
                                    .quantity(quantity)
                                    .units(i.getMEINS())
                                    .component(component)
                                    .build());
                }else {
                    sapRfcLogger.warn("拉取sap的BOM,quantity为0。material={}, component={}", material, tempComponent);
                }
            }else{
                sapRfcLogger.warn("拉取sap的BOM,数据不合规。material={}, component={}, quantity={} ", material, tempComponent, tempQuantity);
            }

        });

        return bomOutDataDOList;
    }

    /*补充最小包装数的设置信息
    private void addPackageMinSet(BomOutDataVO bomOutDataVO){
        LambdaQueryWrapper<PackageMinSetDO> lqw = new LambdaQueryWrapper<>();
        lqw.eq(PackageMinSetDO::getComponent,bomOutDataVO.getComponent());
        PackageMinSetDO packageMinSetDO = packageMinSetMapper.selectOne(lqw);
        if(packageMinSetDO!=null){
            bomOutDataVO.setSetMinNumber(packageMinSetDO.getMin());
            bomOutDataVO.setSetMinUnits(packageMinSetDO.getUnits());
        }
    }
    private void addPackageMinSet(List<BomOutDataVO> bomOutDataVOList){
        Set<String> components = bomOutDataVOList.stream().map(BomOutDataVO::getComponent).collect(toSet());
        LambdaQueryWrapper<PackageMinSetDO> lqw = new LambdaQueryWrapper<>();
        lqw.in(PackageMinSetDO::getComponent,components);
        List<PackageMinSetDO> packageMinSetDOList = packageMinSetMapper.selectList(lqw);
        Map<String, PackageMinSetDO> map_PackageMinSetDO = packageMinSetDOList.stream().collect(Collectors.toMap(PackageMinSetDO::getComponent, p -> p));
        bomOutDataVOList.forEach(e-> {
            PackageMinSetDO packageMinSetDO = map_PackageMinSetDO.get(e.getComponent());
            if(packageMinSetDO!=null){
                e.setSetMinNumber(packageMinSetDO.getMin());
                e.setSetMinUnits(packageMinSetDO.getUnits());
            }
        });
    }
    */

}


