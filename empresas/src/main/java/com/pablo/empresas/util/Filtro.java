package com.pablo.empresas.util;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import java.text.ParseException;
import java.util.Calendar;
import java.util.List;

@Builder
@Getter
@Setter
public class Filtro {

    @Tolerate
    public Filtro(){}

    private String name;
    private String filter;
    private String filterTo;
    private String dateTo;
    private String dateFrom;
    private String filterType;
    private String type;
    private String operator;
    private List<Filtro> condiciones;

    public Double getDouble(String value) {
        try {
            return Double.valueOf(value);
        } catch (Exception e) {
        }
        return null;
    }

    public Long getLong(String value) {
        try {
            return Long.valueOf(value);
        } catch (Exception e) {
        }
        return null;
    }

    public Boolean getBoolean(String value) {
        try {
            return Boolean.valueOf(value);
        } catch (Exception e) {
        }
        return null;
    }

    public Integer getInteger(String value) {
        try {
            return Integer.valueOf(value);
        } catch (Exception e) {
        }
        return null;
    }

    public Calendar getCalendar(String value){
        try {
            return Util.getUsDate(value);
        } catch (ParseException e) {}
        return null;
    }
}
