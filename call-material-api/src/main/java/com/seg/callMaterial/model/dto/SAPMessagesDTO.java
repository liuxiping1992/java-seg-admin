package com.seg.callMaterial.model.dto;

import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("sap返回的msg")
public class SAPMessagesDTO implements Serializable {

    private static final long serialVersionUID = 6741931547487738256L;

    private String NUMBER;
    private String MESSAGE;
    private String TYPE;




}
