package com.seg.callMaterial.model.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class NameCountVO  implements Serializable {
    private static final long serialVersionUID = -4114680441608396733L;
    String name;
    Long value;

}
