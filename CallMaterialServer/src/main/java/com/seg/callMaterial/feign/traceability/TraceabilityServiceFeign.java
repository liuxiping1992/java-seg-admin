package com.seg.callMaterial.feign.traceability;

import com.seg.model.response.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(value = "traceability-web", path = "/traceability")
public interface TraceabilityServiceFeign {
    @RequestMapping(value = "/statIdxHistory/findStatIdxCount", method = RequestMethod.GET)
    Result<Integer> findStatIdxCount(@RequestParam("line") String line,
                                     @RequestParam("station") String station,
                                     @RequestParam("statIdx") String statIdx,
                                     @RequestParam("startTime") String startTime,
                                     @RequestParam("endTime") String endTime);
}
