package com.seg.callMaterial.scheduleTask;

import com.seg.callMaterial.service.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
@EnableScheduling
@EnableAsync
public class ScheduleTask {

    @Value("${calculation.enableCalculateQuantity}")
    private boolean enableCalculateQuantity;
    @Resource
    private GeneralManageService generalManageService;
    @Resource
    private ComponentUseCountService componentUseCountService;


    @Value("${sap-file.enableCopySAP}")
    private boolean enableCopySAP;
    @Resource
    private BomOutDataService bomOutDataService;
    @Resource
    private BaseKanbanInfoService baseKanbanInfoService;



    @Value("${sap-file.enableCallSAP}")
    private boolean enableCallSAP;
    @Resource
    private CallKanbanService callKanbanService;

    @Async
    //@Scheduled(fixedDelay = 5000)  //间隔5秒
    @Scheduled(cron = "${calculation.cronCalculateQuantity}")
    public void calculateQuantity() throws InterruptedException {
        if(enableCalculateQuantity){
            generalManageService.calculateActiveLineCodeQuantity(); // 计算在生产中的产线的产量
            componentUseCountService.calculateComponentUsage();     // 计算原材料消耗计数
        }
    }

    @Async
    @Scheduled(cron = "${sap-file.cronCopySAP}")
    public void copySAPData() throws InterruptedException {
        if(enableCopySAP){
            bomOutDataService.regainDB();                           // 重新获取BOM数据，并更新到DB中
            baseKanbanInfoService.saveOrUpdateSapKanbanList();      // 从SAP批量新增或者更新看板基础信息
        }
    }

    @Async
    @Scheduled(cron = "${sap-file.cronCallSAP}")
    public void callSAPKanBan() throws InterruptedException {
        if(enableCallSAP){
            callKanbanService.runSAPCallKanBan(-1);
        }
    }






}
