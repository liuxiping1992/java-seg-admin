package com.seg.callMaterial.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.callMaterial.config.CalculationConfig;
import com.seg.callMaterial.constant.CallKanbanConstant;
import com.seg.callMaterial.entity.BaseKanbanInfoDO;
import com.seg.callMaterial.entity.CallKanbanDO;
import com.seg.callMaterial.entity.CallKanbanLogDO;
import com.seg.exception.ServiceException;
import com.seg.callMaterial.feign.sap.FeignSapRfcService;
import com.seg.callMaterial.handler.CallKanbanHandler;
import com.seg.callMaterial.mapper.CallKanbanMapper;
import com.seg.callMaterial.model.dto.*;
import com.seg.model.response.Result;
import com.seg.callMaterial.model.vo.BasePvbInfoVO;
import com.seg.callMaterial.model.vo.CallKanbanVO;
import com.seg.callMaterial.service.*;
import com.seg.sapRFC.model.dto.SAPFunctionDto;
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

import static java.util.stream.Collectors.toSet;

/**
 * <p>
 * 看板叫料 服务实现类
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-03-19
 */
@Service
@DS("callMaterialServer")
public class CallKanbanServiceImpl extends ServiceImpl<CallKanbanMapper, CallKanbanDO> implements CallKanbanService {
    
    @Resource
    private CalculationConfig calculationConfig;
    @Resource
    private CallKanbanMapper callKanbanMapper;
    @Resource
    private CallKanbanLogService callKanbanLogService;
    @Resource
    private BasePvbInfoService basePvbInfoService;
    @Resource
    private BaseKanbanInfoService baseKanbanInfoService;
    @Resource
    private FeignSapRfcService feignSapRfcService;
    @Resource
    private SysSettingService sysSettingService;

    /**
     * 查询一个
     */
    @Override
    public CallKanbanVO findOne(CallKanbanSearchDTO searchDTO) {
        LambdaQueryWrapper<CallKanbanDO> qw = getQueryWrapper(searchDTO);
        CallKanbanDO callKanbanDO = callKanbanMapper.selectOne(qw);
        //转VO
        //这里添加属性
        return CallKanbanHandler.copy2CallKanbanVO(callKanbanDO);
    }

    /**
     * 查询清单
     */
    @Override
    public List<CallKanbanVO> findList(CallKanbanSearchDTO searchDTO) {
        LambdaQueryWrapper<CallKanbanDO> qw = getQueryWrapper(searchDTO);
        List<CallKanbanDO> callKanbanDOList = callKanbanMapper.selectList(qw);
        //转VO
        //这里添加属性
        return CallKanbanHandler.copyList2CallKanbanVO(callKanbanDOList);
    }

    /**
     * 没有成功的数量
     */
    @Override
    public Long getNoSuccessCount() {
        return callKanbanMapper.selectCount(Wrappers.<CallKanbanDO>lambdaQuery()
                .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_WAITING).or()
                .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_CALLING).or()
                .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_FAILED));
    }

    /**
     * 根据产线代码查询清单没有成功的清单
     */
    @Override
    public List<CallKanbanVO> getNoSuccessListByLineCode(String lineCode) {
        List<BasePvbInfoVO> pvbInfoVOS = basePvbInfoService.findList(BasePvbInfoSearchDTO.builder().lineCode(lineCode).build());
        Set<String> pvbCodes = pvbInfoVOS.stream().map(BasePvbInfoVO::getPvbCode).collect(toSet());
        List<CallKanbanDO> callKanbanDOList = callKanbanMapper.selectList(Wrappers.<CallKanbanDO>lambdaQuery()
                .in( CallKanbanDO::getPvbCode, pvbCodes).and(i -> i
                        .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_WAITING).or()
                        .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_CALLING).or()
                        .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_FAILED)
                )
                .orderByAsc(CallKanbanDO::getCreateTime));
        return CallKanbanHandler.copyList2CallKanbanVO(callKanbanDOList);
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<CallKanbanVO> findPage(IPageNumDTO iPageNumDTO, CallKanbanSearchDTO searchDTO) {
        Page<CallKanbanDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<CallKanbanDO> qw = getQueryWrapper(searchDTO);
        IPage<CallKanbanDO> iPageCallKanbanDO = this.page(page, qw);
        return iPageCallKanbanDO.convert(CallKanbanHandler::copy2CallKanbanVO);
    }

    /**
     * 状态切换至等待叫料
     */
    @Override
    public boolean changeStateTOWait(List<String> ids) {
        List<CallKanbanDO> callKanbanDOList = callKanbanMapper.selectList(Wrappers.<CallKanbanDO>lambdaQuery().in(CallKanbanDO::getId, ids));
        callKanbanDOList = callKanbanDOList.stream().peek(e->{
                    e.setState(CallKanbanConstant.STATE_WAITING);
                    e.setStartTime(null);
                    e.setDoneTime(null);
                }).collect(Collectors.toList());
        return this.saveOrUpdateBatch(callKanbanDOList);
    }

    @Override
    public boolean changeStateTOCancel(List<String> ids) {
        List<CallKanbanDO> callKanbanDOList = callKanbanMapper.selectList(Wrappers.<CallKanbanDO>lambdaQuery().in(CallKanbanDO::getId, ids));
        callKanbanDOList = callKanbanDOList.stream().peek(e->{
            e.setState(CallKanbanConstant.STATE_CANCEL);
            e.setStartTime(null);
            e.setDoneTime(null);
        }).collect(Collectors.toList());
        return this.saveOrUpdateBatch(callKanbanDOList);
    }

    /**
     * 添加补偿看板需求
     */
    @Override
    public boolean addTypeIsManual(CallKanbanDTO callKanbanDTO) {
        CallKanbanDO callKanbanDO = BeanUtil.copyProperties(callKanbanDTO, CallKanbanDO.class);
        callKanbanDO.setCallType(CallKanbanConstant.CALL_TYPE_MANUAL);
        callKanbanDO.setState(CallKanbanConstant.STATE_WAITING);
        callKanbanDO.setCreateTime(new Date());
        return this.save(callKanbanDO);
    }


    /**
     * 批量新增或者更新
     */
    @Override
    public boolean saveOrUpdateList(List<CallKanbanDTO> callKanbanDTOList) {
        List<CallKanbanDO> callKanbanDOList = BeanUtil.copyToList(callKanbanDTOList, CallKanbanDO.class);
        callKanbanDOList.forEach(i -> {
            /*更新*/
            if (!StrUtil.isBlankIfStr(i.getId())) {
                i.setCreateTime(null);
                /*新建*/
            } else {
                i.setCreateTime(new Date());
            }
        });
        return this.saveOrUpdateBatch(callKanbanDOList);
    }


    /**
     * 根据ids，删除
     */
    @Override
    public boolean deleteByID(List<String> ids) {
        return this.removeBatchByIds(ids);
    }


    /**
     * 运行SAP看板叫料ByIds
     */
    @Override
    public boolean runSAPCallKanBanByIds(List<String> ids) {
        if(ObjectUtil.isEmpty(ids)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "数据为空");
        }
        List<CallKanbanDO> callKanbanDOList = this.baseMapper.selectList(Wrappers.<CallKanbanDO>lambdaQuery()
                .in(CallKanbanDO::getId, ids)
                .orderByAsc(CallKanbanDO::getCreateTime));
        callKanbanDOList.forEach(callKanbanDO -> {
            if(callKanbanDO.getState() == CallKanbanConstant.STATE_SUCCEED){
                throw new ServiceException(Result.Status.ERROR_CUSTOM, callKanbanDO.getId()+"状态是成功。拒绝叫料。");
            }
        });
        callKanbanDOList.forEach(this::runSAPCallKanBanByCallKanbanDO);
        return true;
    }


    /**
     * 运行SAP看板叫料
     */
    @Override
    public boolean runSAPCallKanBan(int max) {
        //查询 看板叫料
        List<CallKanbanDO> callKanbanDOList = this.baseMapper.selectList(Wrappers.<CallKanbanDO>lambdaQuery()
                .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_WAITING)
                .orderByAsc(CallKanbanDO::getCreateTime));
        for (int i = 0; i < callKanbanDOList.size(); i++){
            CallKanbanDO callKanbanDO = callKanbanDOList.get(i);
            runSAPCallKanBanByCallKanbanDO(callKanbanDO);
            if(max > 0 && i >= max-1){
                i = callKanbanDOList.size() + 1;
            }
        }
        return true;
    }


    /**
     * 运行SAP看板叫料时间最早的一个
     */
    @Override
    public boolean runSAPCallKanBanTop1() {
        //查询 看板叫料
        CallKanbanDO callKanbanDO = this.baseMapper.selectOne(Wrappers.<CallKanbanDO>lambdaQuery()
                .eq(CallKanbanDO::getState, CallKanbanConstant.STATE_WAITING)
                .orderByAsc(CallKanbanDO::getCreateTime)
                .last("OFFSET 0 ROWS FETCH NEXT 1 ROWS ONLY"));
        return runSAPCallKanBanByCallKanbanDO(callKanbanDO);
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
        List<CallKanbanDO> callKanbanDOList = reader.readAll(CallKanbanDO.class);

        /*新增*/
        if (StrUtil.similar(mode, "insert") == 1) {
            callKanbanDOList = callKanbanDOList.stream()
                    .filter(i -> StrUtil.isEmpty(i.getId()))
                    .collect(Collectors.toList());
            callKanbanDOList.forEach(i -> {
                i.setCreateTime(new Date());
            });
            if (callKanbanDOList.isEmpty()) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "新增的数据为空");
            } else {
                return this.saveOrUpdateBatch(callKanbanDOList);
            }

            /*覆盖*/
        } else if (StrUtil.similar(mode, "covering") == 1) {
            callKanbanDOList = callKanbanDOList.stream()
                    .filter(i -> !StrUtil.isEmpty(i.getId()))
                    .collect(Collectors.toList());
            callKanbanDOList.forEach(i -> {
            });
            if (callKanbanDOList.isEmpty()) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "覆盖数据为空");
            } else {
                return this.saveOrUpdateBatch(callKanbanDOList);
            }
        } else {
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "模式错误");
        }
    }


    /**
     * Excel导出
     * WEB使用:
     * window.open("http://localhost:5050/callMaterial/callKanban/exportExcel")
     */
    @Override
    public void exportExcel(HttpServletResponse response) throws Exception {

        // 从数据库查询出所有的数据
        List<CallKanbanDO> list = this.list();
        // 通过工具类创建writer 写出到磁盘路径
//        ExcelWriter writer = ExcelUtil.getWriter(filesUploadPath + "/CallKanban信息.xlsx");
        // 在内存操作，写出到浏览器
        ExcelWriter writer = ExcelUtil.getWriter(true);

        //自定义标题别名
        writer.addHeaderAlias("id", "uuid");
        writer.addHeaderAlias("component", "零件号码");
        writer.addHeaderAlias("plant", "工厂代码");
        writer.addHeaderAlias("pvbCode", "PVB代码");
        writer.addHeaderAlias("state", "状态 1.等待叫料 2.叫料中 3.叫料成功 4.叫料失败");
        writer.addHeaderAlias("createTime", "创建时间");
        writer.addHeaderAlias("startTime", "开始叫料时间");
        writer.addHeaderAlias("doneTime", "完成时间");

        // 一次性写出list内的对象到excel，使用默认样式，强制输出标题
        writer.write(list, true);

        // 设置浏览器响应的格式
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode("CallKanban信息", "UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");

        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        out.close();
        writer.close();
    }


    public LambdaQueryWrapper<CallKanbanDO> getQueryWrapper(CallKanbanSearchDTO searchDTO) {
        return Wrappers.<CallKanbanDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getId()), CallKanbanDO::getId, searchDTO.getId())
                .eq(!StrUtil.isBlank(searchDTO.getComponent()), CallKanbanDO::getComponent, searchDTO.getComponent())
                .eq(!StrUtil.isBlank(searchDTO.getPlant()), CallKanbanDO::getPlant, searchDTO.getPlant())
                .eq(!StrUtil.isBlank(searchDTO.getPvbCode()), CallKanbanDO::getPvbCode, searchDTO.getPvbCode())
                .eq(searchDTO.getCallType() != null, CallKanbanDO::getCallType, searchDTO.getCallType())
                .eq(searchDTO.getState() != null, CallKanbanDO::getState, searchDTO.getState())
                .eq(searchDTO.getStartTime() != null, CallKanbanDO::getStartTime, searchDTO.getStartTime())
                .eq(searchDTO.getDoneTime() != null, CallKanbanDO::getDoneTime, searchDTO.getDoneTime())
                .between(
                        searchDTO.getStartCreateTime() != null && searchDTO.getEndCreateTime() != null,
                        CallKanbanDO::getCreateTime, searchDTO.getStartCreateTime(), searchDTO.getEndCreateTime()
                )
                .orderByDesc(CallKanbanDO::getCreateTime);
    }

    private boolean runSAPCallKanBanByCallKanbanDO(CallKanbanDO callKanbanDO){
        if(callKanbanDO.getState() == CallKanbanConstant.STATE_SUCCEED){
            return false;
        }
        if(ObjectUtil.isEmpty(callKanbanDO.getStartTime())){
            callKanbanDO.setStartTime(new Date());                  //开始叫料时间
        }
        callKanbanDO.setState(CallKanbanConstant.STATE_CALLING);    //状态 2.叫料中
        //查询 看板基础信息
        List<BaseKanbanInfoDO> baseKanbanInfoDOList = baseKanbanInfoService.getBaseMapper().selectList(Wrappers.<BaseKanbanInfoDO>lambdaQuery()
                .eq(BaseKanbanInfoDO::getPlant, calculationConfig.getPlantCode())
                .eq(BaseKanbanInfoDO::getComponent, callKanbanDO.getComponent())
                .eq(BaseKanbanInfoDO::getPvbCode, callKanbanDO.getPvbCode())
                .orderByAsc(BaseKanbanInfoDO::getPvbCode)
                .orderByAsc(BaseKanbanInfoDO::getKanbanCode));
        if(baseKanbanInfoDOList.size() == 0){
            //新建 看板叫料日志
            CallKanbanLogDO callKanbanLogDO = new CallKanbanLogDO();
            callKanbanLogDO.setCallId(callKanbanDO.getId());
            callKanbanLogDO.setKanbanCode("null");
            callKanbanLogDO.setCode(5);
            String msg = "{plantCode: "+calculationConfig.getPlantCode()+",  component: "+callKanbanDO.getComponent()+"}.未找到看板信息";
            callKanbanLogDO.setMsg(msg);
            callKanbanLogDO.setCreateTime(new Date());
            callKanbanLogDO.setUpdateTime(new Date());
            callKanbanLogService.save(callKanbanLogDO);

            callKanbanDO.setState(CallKanbanConstant.STATE_FAILED);    //状态 4.叫料失败
        }
        for(int i = 0; i < baseKanbanInfoDOList.size(); i++){
            BaseKanbanInfoDO baseKanbanInfoDO = baseKanbanInfoDOList.get(i);
            String kanbanCode = baseKanbanInfoDO.getKanbanCode();
            SAPMessagesDTO sapMessagesDTO = runSAP_BOM_TO(kanbanCode);
            int code = sapMessagesDTO.getNUMBER().equalsIgnoreCase("001") ? 1:4;
            //新建 看板叫料日志
            CallKanbanLogDO callKanbanLogDO = new CallKanbanLogDO();
            callKanbanLogDO.setCallId(callKanbanDO.getId());
            callKanbanLogDO.setKanbanCode(kanbanCode);
            callKanbanLogDO.setCode(code);
            callKanbanLogDO.setMsg(sapMessagesDTO.getMESSAGE());
            callKanbanLogDO.setCreateTime(new Date());
            callKanbanLogDO.setUpdateTime(new Date());
            callKanbanLogService.save(callKanbanLogDO);
            //SAP执行成功 跳出循环
            if( code == 1){
                callKanbanDO.setState(CallKanbanConstant.STATE_SUCCEED);    //状态 3.叫料成功
                callKanbanDO.setDoneTime(new Date());                       //完成时间
                i = baseKanbanInfoDOList.size()+1;
                break;
            }else{
                callKanbanDO.setState(CallKanbanConstant.STATE_FAILED);    //状态 4.叫料失败
            }
        }
        this.baseMapper.updateById(callKanbanDO);
        return true;
    }

    private SAPMessagesDTO runSAP_BOM_TO(String kanbanCode){
        JSONObject reObj = feignSapRfcService.doAnyFunction(SAPFunctionDto.builder()
                .functionName("ZKANBAN_BOM_TO")
                .inputParamMap(MapUtil.builder(new HashMap<String, String>())
                        .put("PKKEY", kanbanCode)
                        .build())
                .build());
        String message = reObj.getByPath("Message", String.class);
        if(!StrUtil.isBlank(message)){
            SAPMessagesDTO sapMessagesDTO = new SAPMessagesDTO();
            sapMessagesDTO.setNUMBER("000");
            sapMessagesDTO.setMESSAGE(message);
            return sapMessagesDTO;
        }

        SAPMessagesDTO messages = reObj.getByPath("ZKANBAN_BOM_TO.TABLES.MESSAGES.item", SAPMessagesDTO.class);
        if(StrUtil.isBlank(messages.getNUMBER())){
            SAPMessagesDTO messages_0 = reObj.getByPath("ZKANBAN_BOM_TO.TABLES.MESSAGES.item.0", SAPMessagesDTO.class);
            if(StrUtil.isBlank(messages_0.getNUMBER())){
                SAPMessagesDTO sapMessagesDTO = new SAPMessagesDTO();
                sapMessagesDTO.setNUMBER("000");
                sapMessagesDTO.setMESSAGE(message);
                return sapMessagesDTO;
            }
            return messages_0;
        }
        return messages;
    }

}


