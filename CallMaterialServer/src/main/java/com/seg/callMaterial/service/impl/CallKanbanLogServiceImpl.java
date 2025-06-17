package com.seg.callMaterial.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.callMaterial.entity.CallKanbanLogDO;
import com.seg.exception.ServiceException;
import com.seg.callMaterial.handler.CallKanbanLogHandler;
import com.seg.callMaterial.mapper.CallKanbanLogMapper;
import com.seg.callMaterial.model.dto.CallKanbanLogDTO;
import com.seg.callMaterial.model.dto.CallKanbanLogSearchDTO;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.model.response.Result;
import com.seg.callMaterial.model.vo.CallKanbanLogVO;
import com.seg.callMaterial.service.CallKanbanLogService;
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
import java.util.stream.Collectors;

/**
 * <p>
 * 看板叫料日志 服务实现类
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-03-19
 */
@Service
public class CallKanbanLogServiceImpl extends ServiceImpl<CallKanbanLogMapper, CallKanbanLogDO> implements CallKanbanLogService {

    @Resource
    private CallKanbanLogMapper callKanbanLogMapper;

    /**
     * 查询一个
     */
    @Override
    public CallKanbanLogVO findOne(CallKanbanLogSearchDTO searchDTO) {
        LambdaQueryWrapper<CallKanbanLogDO> qw = getQueryWrapper(searchDTO);
        CallKanbanLogDO callKanbanLogDO = callKanbanLogMapper.selectOne(qw);
        //转VO
        //这里添加属性
        return CallKanbanLogHandler.copy2CallKanbanLogVO(callKanbanLogDO);
    }

    /**
     * 查询清单
     */
    @Override
    public List<CallKanbanLogVO> findList(CallKanbanLogSearchDTO searchDTO) {
        LambdaQueryWrapper<CallKanbanLogDO> qw = getQueryWrapper(searchDTO);
        List<CallKanbanLogDO> callKanbanLogDOList = callKanbanLogMapper.selectList(qw);
        //转VO
        //这里添加属性
        return CallKanbanLogHandler.copyList2CallKanbanLogVO(callKanbanLogDOList);
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<CallKanbanLogVO> findPage(IPageNumDTO iPageNumDTO, CallKanbanLogSearchDTO searchDTO) {
        Page<CallKanbanLogDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<CallKanbanLogDO> qw = getQueryWrapper(searchDTO);
        IPage<CallKanbanLogDO> iPageCallKanbanLogDO = this.page(page, qw);
        return iPageCallKanbanLogDO.convert(CallKanbanLogHandler::copy2CallKanbanLogVO);
    }


    /**
     * 批量新增或者更新
     */
    @Override
    public boolean saveOrUpdateList(List<CallKanbanLogDTO> callKanbanLogDTOList) {
        List<CallKanbanLogDO> callKanbanLogDOList = BeanUtil.copyToList(callKanbanLogDTOList, CallKanbanLogDO.class);
        callKanbanLogDOList.forEach(i -> {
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
        return this.saveOrUpdateBatch(callKanbanLogDOList);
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
        List<CallKanbanLogDO> callKanbanLogDOList = reader.readAll(CallKanbanLogDO.class);

        /*新增*/
        if (StrUtil.similar(mode, "insert") == 1) {
            callKanbanLogDOList = callKanbanLogDOList.stream()
                    .filter(i -> StrUtil.isEmpty(i.getId()))
                    .collect(Collectors.toList());
            callKanbanLogDOList.forEach(i -> {
                i.setCreateTime(new Date());
                i.setUpdateTime(new Date());
            });
            if (callKanbanLogDOList.isEmpty()) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "新增的数据为空");
            } else {
                return this.saveOrUpdateBatch(callKanbanLogDOList);
            }

            /*覆盖*/
        } else if (StrUtil.similar(mode, "covering") == 1) {
            callKanbanLogDOList = callKanbanLogDOList.stream()
                    .filter(i -> !StrUtil.isEmpty(i.getId()))
                    .collect(Collectors.toList());
            callKanbanLogDOList.forEach(i -> {
                i.setUpdateTime(new Date());                              //修改时间
            });
            if (callKanbanLogDOList.isEmpty()) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "覆盖数据为空");
            } else {
                return this.saveOrUpdateBatch(callKanbanLogDOList);
            }
        } else {
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "模式错误");
        }
    }


    /**
     * Excel导出
     * WEB使用:
     * window.open("http://localhost:5050/callMaterial/callKanbanLog/exportExcel")
     */
    @Override
    public void exportExcel(HttpServletResponse response) throws Exception {

        // 从数据库查询出所有的数据
        List<CallKanbanLogDO> list = this.list();
        // 通过工具类创建writer 写出到磁盘路径
//        ExcelWriter writer = ExcelUtil.getWriter(filesUploadPath + "/CallKanbanLog信息.xlsx");
        // 在内存操作，写出到浏览器
        ExcelWriter writer = ExcelUtil.getWriter(true);

        //自定义标题别名
        writer.addHeaderAlias("id", "id");
        writer.addHeaderAlias("callId", "看板叫料的id");
        writer.addHeaderAlias("kanbanCode", "Kanban号");
        writer.addHeaderAlias("code", "自定义代码 1.成功 -1.系统运行错误  4&5.叫料不成功");
        writer.addHeaderAlias("msg", "SAP反馈信息/运行信息");
        writer.addHeaderAlias("createTime", "创建时间");
        writer.addHeaderAlias("updateTime", "更新时间");

        // 一次性写出list内的对象到excel，使用默认样式，强制输出标题
        writer.write(list, true);

        // 设置浏览器响应的格式
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode("CallKanbanLog信息", "UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");

        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        out.close();
        writer.close();
    }


    public LambdaQueryWrapper<CallKanbanLogDO> getQueryWrapper(CallKanbanLogSearchDTO searchDTO) {
        return Wrappers.<CallKanbanLogDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getId()), CallKanbanLogDO::getId, searchDTO.getId())
                .eq(!StrUtil.isBlank(searchDTO.getCallId()), CallKanbanLogDO::getCallId, searchDTO.getCallId())
                .eq(!StrUtil.isBlank(searchDTO.getKanbanCode()), CallKanbanLogDO::getKanbanCode, searchDTO.getKanbanCode())
                .eq(searchDTO.getCode() != null, CallKanbanLogDO::getCode, searchDTO.getCode())
                .eq(!StrUtil.isBlank(searchDTO.getMsg()), CallKanbanLogDO::getMsg, searchDTO.getMsg())
                .between(
                        searchDTO.getStartCreateTime() != null && searchDTO.getEndCreateTime() != null,
                        CallKanbanLogDO::getCreateTime, searchDTO.getStartCreateTime(), searchDTO.getEndCreateTime()
                )
                .orderByDesc(CallKanbanLogDO::getCreateTime);
    }


}


