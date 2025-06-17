package com.seg.sapRFC.runner;

import com.sap.conn.jco.*;
import com.sap.conn.jco.ext.DestinationDataProvider;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Properties;


@Component
public class RfcFormalRunner {

    @Resource
    private SAPFormalConfig sapFormalConfig;

    private static final String ABAP_DESTINATION_FILE_NAME = "ABAP_Formal_POOL";

    private JCoDestination destination;


    @PostConstruct
    private void init(){
        try {
            connect();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* 连接SAP */
    private void connect() throws Exception {
        String host = sapFormalConfig.getHost();
        String system = sapFormalConfig.getSystem();
        String clientName = sapFormalConfig.getClientName();
        String userId = sapFormalConfig.getUserId();
        String password = sapFormalConfig.getPassword();
        String language = sapFormalConfig.getLanguage();
        String jcoPeakLimit = sapFormalConfig.getJcoPeakLimit();
        String jcoPoolCapacity = sapFormalConfig.getJcoPoolCapacity();

        Properties connectProperties = new Properties();
        connectProperties.clear();
        connectProperties.setProperty(DestinationDataProvider.JCO_ASHOST, host);                    //sap服务器地址 fmvsegsap58
        connectProperties.setProperty(DestinationDataProvider.JCO_SYSNR, system);                   //系统编号，找SAP核对写00就可以了
        connectProperties.setProperty(DestinationDataProvider.JCO_CLIENT, clientName);              //集团号，不知道就问你们的sap basis
        connectProperties.setProperty(DestinationDataProvider.JCO_USER, userId);                    //帐号
        connectProperties.setProperty(DestinationDataProvider.JCO_PASSWD, password);                //密码
        connectProperties.setProperty(DestinationDataProvider.JCO_LANG, language);                  //语言
        connectProperties.setProperty(DestinationDataProvider.JCO_PEAK_LIMIT, jcoPeakLimit);        //最大活动连接数,0表示无限制
        connectProperties.setProperty(DestinationDataProvider.JCO_POOL_CAPACITY, jcoPoolCapacity);  //空闲连接数，如果为0，则没有连接池效果，默认为1

        try {
            createDataFile(ABAP_DESTINATION_FILE_NAME, connectProperties);
            destination = JCoDestinationManager.getDestination(ABAP_DESTINATION_FILE_NAME);
        } catch (JCoException ex) {
            throw new Exception("SAP连接失败" + ex.getMessage());
        }
    }

    /*生成SAP连接需要的Destination文件*/
    private static void createDataFile(String fileName, Properties properties) throws Exception {
        File cfg = new File(fileName + ".jcoDestination");
        try {
            FileOutputStream fos = new FileOutputStream(cfg, false);
            properties.store(fos, "SAP Logon parameters2");
            fos.close();
        } catch (Exception e) {
            throw new Exception("不能创建SAP连接需要的Destination文件" + cfg.getName());
        }
    }








    public JCoDestination getDestination() throws JCoException{
        destination = JCoDestinationManager.getDestination(ABAP_DESTINATION_FILE_NAME);
        return destination;
    }

    public JCoFunction getFunction(JCoDestination destination, String functionName) throws JCoException {
        JCoRepository jCoRepository = destination.getRepository();
        return jCoRepository.getFunctionTemplate(functionName).getFunction();
    }


}
