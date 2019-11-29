package com.pablo.empresas.util;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import javax.validation.constraints.NotNull;
import java.util.Calendar;

@Builder
@Getter
@Setter
public class Filtro {

    @Tolerate
    public Filtro(){}

    @NotNull
    private String name;
    @NotNull
    private String filter;
    @JsonIgnore
    private Double doubleValue;
    @JsonIgnore
    private Long longValue;
    @JsonIgnore
    private Boolean booleanValue;
    @JsonIgnore
    private Calendar calendarValue;
    @JsonIgnore
    private Integer integerValue;
    @JsonIgnore
    private String value;
    @JsonIgnore
    private String filterType;
    @NotNull
    private String type;

    public void calculateValues(){
        value = filter;
        try{
            longValue = Long.parseLong(filter);
        }catch(Exception e){}
        try{
            doubleValue = Double.valueOf(filter);
        }catch(Exception e){}
        try{
            booleanValue = Boolean.valueOf(filter);
        }catch(Exception e){}
        try{
            calendarValue = Util.getUsDate(filter);
        }catch(Exception e){}
        try{
            integerValue = Integer.valueOf(filter);
        }catch(Exception e){}
    }
}
