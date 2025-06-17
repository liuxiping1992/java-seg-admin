package com.seg.callMaterial.config;


import com.seg.callMaterial.model.dto.LineStationDTO;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@Component
@ConfigurationProperties("calculation")
public class CalculationConfig {

    private String plantCode;

    private boolean enableCalculateQuantity;

    private String cronCalculateQuantity;

    private List<LineStationDTO> lineStationDTOList;
}
