package com.seg.callMaterial.service;

import cn.hutool.json.JSONObject;

public interface ITestService {

    boolean getTest();

    JSONObject testBOMbySAPRFCSERVICE();

    JSONObject testPVBbySAPRFCSERVICE();

    JSONObject testKANBANbySAPRFCSERVICE();
}
