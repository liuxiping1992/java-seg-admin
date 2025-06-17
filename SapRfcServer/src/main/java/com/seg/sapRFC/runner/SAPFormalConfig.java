package com.seg.sapRFC.runner;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties("sap-config.formal")
public class SAPFormalConfig {

    private String host;
    private String system;
    private String clientName;
    private String language;
    private String userId;
    private String password;
    private String jcoPeakLimit;
    private String jcoPoolCapacity;

}
