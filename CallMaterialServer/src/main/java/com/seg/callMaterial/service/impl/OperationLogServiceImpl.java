package com.seg.callMaterial.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.seg.callMaterial.entity.OperationLogDO;
import com.seg.exception.ServiceException;
import com.seg.callMaterial.mapper.OperationLogMapper;
import com.seg.callMaterial.service.OperationLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.callMaterial.model.vo.OperationLogVO;
import com.seg.callMaterial.model.dto.OperationLogDTO;
import com.seg.callMaterial.handler.OperationLogHandler;
import com.seg.callMaterial.model.dto.OperationLogSearchDTO;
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
 * 操作日志 服务实现类
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-23
 */
@Service
@DS("callMaterialServer")
public class OperationLogServiceImpl extends ServiceImpl<OperationLogMapper, OperationLogDO> implements OperationLogService {

    @Resource
    private OperationLogMapper operationLogMapper;

    /**
     * 查询一个
     */
    @Override
    public OperationLogVO findOne(OperationLogSearchDTO searchDTO){
        LambdaQueryWrapper<OperationLogDO> qw = getQueryWrapper(searchDTO);
        OperationLogDO operationLogDO = operationLogMapper.selectOne(qw);
        //转VO
        OperationLogVO operationLogVO = OperationLogHandler.copy2OperationLogVO(operationLogDO);
        //这里添加属性
        return operationLogVO;
    }

    /**
     * 查询清单
     */
    @Override
    public List<OperationLogVO> findList(OperationLogSearchDTO searchDTO){
        LambdaQueryWrapper<OperationLogDO> qw = getQueryWrapper(searchDTO);
        List<OperationLogDO> operationLogDOList = operationLogMapper.selectList(qw);
        //转VO
        List<OperationLogVO> operationLogVOList = OperationLogHandler.copyList2OperationLogVO(operationLogDOList);
        //这里添加属性
        return operationLogVOList;
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<OperationLogVO> findPage(IPageNumDTO iPageNumDTO, OperationLogSearchDTO searchDTO){
        Page<OperationLogDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<OperationLogDO> qw = getQueryWrapper(searchDTO);
        IPage<OperationLogDO> iPageOperationLogDO = this.page(page, qw);
        return iPageOperationLogDO.convert(operationLogDO -> OperationLogHandler.copy2OperationLogVO(operationLogDO) );
    }


    /**
     * 批量新增或者更新
     */
    @Override
    public boolean saveOrUpdateList(List<OperationLogDTO> operationLogDTOList){
        List<OperationLogDO> operationLogDOList = BeanUtil.copyToList(operationLogDTOList, OperationLogDO.class);
        if(operationLogDOList.size()==0){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "没有需要更新或新增的数据！");
        }
        operationLogDOList.forEach(i -> {
            /*更新*/
            if (!StrUtil.isBlankIfStr(i.getId())) {
                i.setCreateTime(null);
                /*新建*/
            } else {
                i.setCreateTime(new Date());
            }
        });
        return this.saveOrUpdateBatch(operationLogDOList);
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
        List<OperationLogDO> operationLogDOList = reader.readAll(OperationLogDO.class);

        /*新增*/
        if (StrUtil.similar(mode, "insert") == 1) {
            operationLogDOList = operationLogDOList.stream()
                    .filter(i -> StrUtil.isEmpty(i.getId()))
                    .collect(Collectors.toList());
            operationLogDOList.forEach(i -> {
                i.setCreateTime(new Date());
            });
            if (operationLogDOList.isEmpty()) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM,"新增的数据为空");
            } else {
                return this.saveOrUpdateBatch(operationLogDOList);
            }

            /*覆盖*/
        } else if (StrUtil.similar(mode, "covering") == 1) {
            operationLogDOList = operationLogDOList.stream()
                    .filter(i -> !StrUtil.isEmpty(i.getId()))
                    .collect(Collectors.toList());
            /* operationLogDOList.forEach(i -> {
                i.setUpdateTime(new Date());                              //修改时间
            }); */
            if (operationLogDOList.isEmpty()) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM,"覆盖数据为空");
            } else {
                return this.saveOrUpdateBatch(operationLogDOList);
            }
        } else {
            throw new ServiceException(Result.Status.ERROR_CUSTOM,"模式错误");
        }
    }


    /**
     * Excel导出
     * WEB使用:
     *  window.open("http://localhost:5050/callMaterial/operationLog/exportExcel")
     */
    @Override
    public void exportExcel(HttpServletResponse response) throws Exception{

        // 从数据库查询出所有的数据
        List<OperationLogDO> list = this.list();
        // 通过工具类创建writer 写出到磁盘路径
//        ExcelWriter writer = ExcelUtil.getWriter(filesUploadPath + "/OperationLog信息.xlsx");
        // 在内存操作，写出到浏览器
        ExcelWriter writer = ExcelUtil.getWriter(true);

        //自定义标题别名
        writer.addHeaderAlias("id", "主键ID");
        writer.addHeaderAlias("ip", "ip地址");
        writer.addHeaderAlias("requestUrl", "请求地址");
        writer.addHeaderAlias("method", "执行的方法");
        writer.addHeaderAlias("result", "操作结果");
        writer.addHeaderAlias("parameter", "请求参数");
        writer.addHeaderAlias("resultValue", "返回值");
        writer.addHeaderAlias("exString", "错误信息");
        writer.addHeaderAlias("content", "日志描述");
        writer.addHeaderAlias("notes", "备注");
        writer.addHeaderAlias("userName", "操作者");
        writer.addHeaderAlias("createTime", "创建时间");

        // 一次性写出list内的对象到excel，使用默认样式，强制输出标题
        writer.write(list, true);

        // 设置浏览器响应的格式
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode("OperationLog信息", "UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");

        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        out.close();
        writer.close();
    }


    public LambdaQueryWrapper<OperationLogDO> getQueryWrapper(OperationLogSearchDTO searchDTO){
        return Wrappers.<OperationLogDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getId()), OperationLogDO::getId, searchDTO.getId())
                .like(!StrUtil.isBlank(searchDTO.getIp()), OperationLogDO::getIp, searchDTO.getIp())
                .like(!StrUtil.isBlank(searchDTO.getRequestUrl()), OperationLogDO::getRequestUrl, searchDTO.getRequestUrl())
                .like(!StrUtil.isBlank(searchDTO.getMethod()), OperationLogDO::getMethod, searchDTO.getMethod())
                .like(!StrUtil.isBlank(searchDTO.getResult()), OperationLogDO::getResult, searchDTO.getResult())
                .like(!StrUtil.isBlank(searchDTO.getParameter()), OperationLogDO::getParameter, searchDTO.getParameter())
                .like(!StrUtil.isBlank(searchDTO.getResultValue()), OperationLogDO::getResultValue, searchDTO.getResultValue())
                .like(!StrUtil.isBlank(searchDTO.getExString()), OperationLogDO::getExString, searchDTO.getExString())
                .like(!StrUtil.isBlank(searchDTO.getContent()), OperationLogDO::getContent, searchDTO.getContent())
                .like(!StrUtil.isBlank(searchDTO.getNotes()), OperationLogDO::getNotes, searchDTO.getNotes())
                .like(!StrUtil.isBlank(searchDTO.getUserName()), OperationLogDO::getUserName, searchDTO.getUserName())
                .between(
                    searchDTO.getStartCreateTime()!=null&&searchDTO.getEndCreateTime()!=null,
                    OperationLogDO::getCreateTime,searchDTO.getStartCreateTime(),searchDTO.getEndCreateTime()
                )
                .orderByDesc(OperationLogDO::getCreateTime)
                ;
    }




}


