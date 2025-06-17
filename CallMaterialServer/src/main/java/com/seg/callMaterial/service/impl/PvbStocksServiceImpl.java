package com.seg.callMaterial.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.entity.PvbStocksDO;
import com.seg.exception.ServiceException;
import com.seg.callMaterial.mapper.PvbStocksMapper;
import com.seg.callMaterial.service.PvbStocksService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.callMaterial.model.vo.PvbStocksVO;
import com.seg.callMaterial.model.dto.PvbStocksDTO;
import com.seg.callMaterial.handler.PvbStocksHandler;
import com.seg.callMaterial.model.dto.PvbStocksSearchDTO;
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

/**
 * <p>
 * PVB库存信息 服务实现类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-25
 */
@Service
@DS("callMaterialServer")
public class PvbStocksServiceImpl extends ServiceImpl<PvbStocksMapper, PvbStocksDO> implements PvbStocksService {

    @Resource
    private PvbStocksMapper pvbStocksMapper;

    /**
     * 查询一个
     */
    @Override
    public PvbStocksVO findOne(PvbStocksSearchDTO searchDTO) {
        LambdaQueryWrapper<PvbStocksDO> qw = getQueryWrapper(searchDTO);
        PvbStocksDO pvbStocksDO = pvbStocksMapper.selectOne(qw);
        //转VO
        PvbStocksVO pvbStocksVO = PvbStocksHandler.copy2PvbStocksVO(pvbStocksDO);
        //这里添加属性
        return pvbStocksVO;
    }

    /**
     * 查询清单
     */
    @Override
    public List<PvbStocksVO> findList(PvbStocksSearchDTO searchDTO) {
        LambdaQueryWrapper<PvbStocksDO> qw = getQueryWrapper(searchDTO);
        List<PvbStocksDO> pvbStocksDOList = pvbStocksMapper.selectList(qw);
        //转VO
        List<PvbStocksVO> pvbStocksVOList = PvbStocksHandler.copyList2PvbStocksVO(pvbStocksDOList);
        //这里添加属性
        return pvbStocksVOList;
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<PvbStocksVO> findPage(IPageNumDTO iPageNumDTO, PvbStocksSearchDTO searchDTO) {
        Page<PvbStocksDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<PvbStocksDO> qw = getQueryWrapper(searchDTO);
        IPage<PvbStocksDO> iPagePvbStocksDO = this.page(page, qw);
        return iPagePvbStocksDO.convert(pvbStocksDO -> PvbStocksHandler.copy2PvbStocksVO(pvbStocksDO));
    }


    /**
     * 批量新增或者更新
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveOrUpdateList(List<PvbStocksDTO> pvbStocksDTOList) {
        List<PvbStocksDO> pvbStocksDOList = BeanUtil.copyToList(pvbStocksDTOList, PvbStocksDO.class);
        int doCount=0;
        for (int i=0;i<pvbStocksDOList.size();i++){
            PvbStocksDO pvbStocksDO = pvbStocksDOList.get(i);
            if(StrUtil.isBlank(pvbStocksDO.getPvbCode())){
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "必须有PVB代码");
            }
            //搜索条件
            LambdaQueryWrapper<PvbStocksDO> qw = Wrappers.<PvbStocksDO>lambdaQuery()
                    .eq(PvbStocksDO::getPvbCode, pvbStocksDO.getPvbCode())
                    .eq(PvbStocksDO::getComponent, pvbStocksDO.getComponent());
            //数据库中的零件
            PvbStocksDO tempData = pvbStocksMapper.selectOne(qw);
            //新增
            if(tempData==null){
                pvbStocksMapper.insert(pvbStocksDO);
            //修改
            }else{
                if(pvbStocksDO.getMarketStocks()!= null){
                    tempData.setMarketStocks(pvbStocksDO.getMarketStocks());
                }
                if(pvbStocksDO.getPvbStocks()!=null){
                    tempData.setPvbStocks(pvbStocksDO.getPvbStocks());
                }
                if(!StrUtil.isBlank(pvbStocksDO.getUnits())){
                    tempData.setUnits(pvbStocksDO.getUnits());
                }
                pvbStocksMapper.update(tempData,qw);
            }
            doCount = i+1;
        }
        if(doCount<pvbStocksDOList.size()){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "新增或修改失败！请检查数据源！");
        }
        return true;
    }


    /**
     * 根据PVB代码和零件号码删除
     */
    @Override
    public boolean deleteByPvbCodeAndComponent(List<PvbStocksDTO> pvbStocksDTOList) {
        pvbStocksDTOList.forEach(p->{
            LambdaQueryWrapper<PvbStocksDO> qw = Wrappers.<PvbStocksDO>lambdaQuery()
                    .eq(PvbStocksDO::getPvbCode, p.getPvbCode())
                    .eq(PvbStocksDO::getComponent, p.getComponent());
            pvbStocksMapper.delete(qw);
        });
        return false;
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
        List<PvbStocksDO> pvbStocksDOList = reader.readAll(PvbStocksDO.class);

        /*新增*/
        if (StrUtil.similar(mode, "insert") == 1) {
            int doCount=0;
            for (int i=0;i<pvbStocksDOList.size();i++){
                PvbStocksDO pvbStocksDO = pvbStocksDOList.get(i);
                if(StrUtil.isBlank(pvbStocksDO.getComponent())){
                    throw new ServiceException(Result.Status.ERROR_CUSTOM, "必须有零件号码");
                }
                //搜索条件
                LambdaQueryWrapper<PvbStocksDO> qw = Wrappers.<PvbStocksDO>lambdaQuery()
                        .eq(PvbStocksDO::getComponent, pvbStocksDO.getComponent());
                //数据库中的零件
                PvbStocksDO tempData = pvbStocksMapper.selectOne(qw);
                //新增
                if(tempData==null){
                    pvbStocksMapper.insert(pvbStocksDO);
                    doCount = i+1;
                }
            }
            if(doCount<pvbStocksDOList.size()){
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "新增失败！请检查数据源！");
            }
            /*覆盖*/
        } else if (StrUtil.similar(mode, "covering") == 1) {
            int doCount=0;
            for (int i=0;i<pvbStocksDOList.size();i++){
                PvbStocksDO pvbStocksDO = pvbStocksDOList.get(i);
                if(StrUtil.isBlank(pvbStocksDO.getComponent())){
                    throw new ServiceException(Result.Status.ERROR_CUSTOM, "必须有零件号码");
                }
                //搜索条件
                LambdaQueryWrapper<PvbStocksDO> qw = Wrappers.<PvbStocksDO>lambdaQuery()
                        .eq(PvbStocksDO::getPvbCode, pvbStocksDO.getPvbCode())
                        .eq(PvbStocksDO::getComponent, pvbStocksDO.getComponent());
                //数据库中的零件
                PvbStocksDO tempData = pvbStocksMapper.selectOne(qw);
                //修改
                if(tempData!=null){
                    if(pvbStocksDO.getMarketStocks()!= null){
                        tempData.setMarketStocks(pvbStocksDO.getMarketStocks());
                    }
                    if(pvbStocksDO.getPvbStocks()!=null){
                        tempData.setPvbStocks(pvbStocksDO.getPvbStocks());
                    }
                    if(!StrUtil.isBlank(pvbStocksDO.getUnits())){
                        tempData.setUnits(pvbStocksDO.getUnits());
                    }
                    pvbStocksMapper.update(tempData,qw);
                    doCount = i+1;
                }
            }
            if(doCount<pvbStocksDOList.size()){
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "修改失败！请检查数据源！");
            }
        } else {
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "模式错误");
        }
        return true;
    }


    /**
     * Excel导出
     * WEB使用:
     * window.open("http://localhost:5050/callMaterial/pvbStocks/exportExcel")
     */
    @Override
    public void exportExcel(HttpServletResponse response) throws Exception {

        // 从数据库查询出所有的数据
        List<PvbStocksDO> list = this.list();
        // 通过工具类创建writer 写出到磁盘路径
//        ExcelWriter writer = ExcelUtil.getWriter(filesUploadPath + "/PvbStocks信息.xlsx");
        // 在内存操作，写出到浏览器
        ExcelWriter writer = ExcelUtil.getWriter(true);

        //自定义标题别名
        writer.addHeaderAlias("pvbCode", "PVB代码");
        writer.addHeaderAlias("component", "零件号码");
        writer.addHeaderAlias("marketStocks", "线边超市库存");
        writer.addHeaderAlias("pvbStocks", "PVB库存数");
        writer.addHeaderAlias("units", "单位");

        // 一次性写出list内的对象到excel，使用默认样式，强制输出标题
        writer.write(list, true);

        // 设置浏览器响应的格式
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode("PvbStocks信息", "UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");

        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        out.close();
        writer.close();
    }


    /*删除所有数据
    private void deleteAll(){
        LambdaQueryWrapper<PvbStocksDO> lqw = new LambdaQueryWrapper<>();
        lqw.isNotNull( PvbStocksDO::getComponent);
        int delInt = pvbStocksMapper.delete(lqw);
    }
    */



    public LambdaQueryWrapper<PvbStocksDO> getQueryWrapper(PvbStocksSearchDTO searchDTO) {
        return Wrappers.<PvbStocksDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getPvbCode()), PvbStocksDO::getPvbCode, searchDTO.getPvbCode())
                .eq(!StrUtil.isBlank(searchDTO.getComponent()), PvbStocksDO::getComponent, searchDTO.getComponent())
                .eq(searchDTO.getMarketStocks()!=null, PvbStocksDO::getMarketStocks, searchDTO.getMarketStocks())
                .eq(searchDTO.getPvbStocks()!=null, PvbStocksDO::getPvbStocks, searchDTO.getPvbStocks())
                .eq(!StrUtil.isBlank(searchDTO.getUnits()), PvbStocksDO::getUnits, searchDTO.getUnits())
                .orderByAsc(PvbStocksDO::getPvbCode)
                .orderByAsc(PvbStocksDO::getComponent)
                ;
    }


}


