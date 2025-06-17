package com.seg.callMaterial.feign.traceability;

public interface FeignTraceabilityService {



    Integer findStatIdxCount(String line, String station, String statIdx, String startTime, String endTime);

}
