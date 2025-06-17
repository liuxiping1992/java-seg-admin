package com.seg.callMaterial.constant;


/**
 * FileDataHandleServiceImpl中的常量
 */
public class BOMFileDataHandleConstant {

    public static final String REG_MATERIAL = "^\\|((?!Plnt)(?!Records)(?!Data))(\\S|\\s)*\\|$";      // 方式二、^\|\d*\|(\S|\s)*\|$

    public static final String REG_COMPONENT = "^\\|((?!SupplyArea)(?!Records)(?!Data))(\\S|\\s)*\\|$";

}

