package com.seg.callMaterial.feign.traceability;


import com.seg.model.response.Result;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class FeignTraceabilityServiceImpl implements FeignTraceabilityService {

    @Resource
    private TraceabilityServiceFeign traceabilityServiceFeign;


    @Override
    public Integer findStatIdxCount(String line, String station, String statIdx, String startTime, String endTime) {
        Result<Integer> result= traceabilityServiceFeign.findStatIdxCount(line, station, statIdx, startTime, endTime);
        String code = result.getCode();
        if( !code.equals(Result.Status.OK.getCode())){
            return null;
        }else{
            return result.getData();
        }
    }
}
