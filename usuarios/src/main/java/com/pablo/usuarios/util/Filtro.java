package com.pablo.usuarios.util;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

@Builder
@Getter
@Setter
public class Filtro {

    @Tolerate
    public Filtro(){}

    private String name;
    private String filter;
    @JsonIgnore private Double doubleValue;
    @JsonIgnore private Long longValue;
    @JsonIgnore private Boolean booleanValue;
    @JsonIgnore private String value;
    @JsonIgnore private String filterType;
    private String type;
}
