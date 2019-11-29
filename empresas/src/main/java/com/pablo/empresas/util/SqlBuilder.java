package com.pablo.empresas.util;

import org.springframework.stereotype.Component;

import javax.persistence.Query;
import java.lang.reflect.Field;
import java.util.Calendar;

@Component
public class SqlBuilder {

    public FiltroWrapper filtroWrapper;
    public String clase;

    public String order(){
        String order = "";
        if(filtroWrapper.getSortModel() != null){
            for(SortModel sort: filtroWrapper.getSortModel()){
                if(!order.isEmpty())
                    order += ", ";
                order += sort.getColId() + " " + sort.getSort();
            }
        }
        if(!order.isEmpty())
            order = " ORDER BY " + order;
        return order;
    }

    public String where() {
        String where = "";
        if(filtroWrapper.getFiltros() != null)
            for (Filtro filtro: filtroWrapper.getFiltros()) {
                if(!where.isEmpty())
                    where += " AND ";
                if(filtro.getName().equals("fechaCreacion") || filtro.getName().equals("fechaActualizacion")){
                    filtro.setType("between");
                    where += filtro.getName() + " " + tipoOperador(filtro.getType()) + " " + tipoParameter(filtro.getType(), filtro.getName());
                }
                else
                    where += filtro.getName() + " " + tipoOperador(filtro.getType()) + " :" + filtro.getName().replace(".", "");
            }
        if(!where.isEmpty())
            where = " WHERE " + where;
        return where;
    }

    public void setParametersWhere(Query query) throws ClassNotFoundException, NoSuchFieldException, SecurityException {
        if(filtroWrapper.getFiltros() != null)
            for (Filtro filtro: filtroWrapper.getFiltros()) {
                filtro.calculateValues();
                String type = getType(filtro.getName());
                if(type.endsWith("Long"))
                    query.setParameter(filtro.getName().replace(".",""), filtro.getLongValue());
                else if(type.endsWith("Integer"))
                    query.setParameter(filtro.getName().replace(".",""), filtro.getIntegerValue());
                else if(type.endsWith("Boolean"))
                    query.setParameter(filtro.getName().replace(".",""), filtro.getBooleanValue());
                else if(type.endsWith("Double"))
                    query.setParameter(filtro.getName().replace(".",""), filtro.getDoubleValue());
                else if(type.endsWith("Calendar")){
                    Calendar hasta = Calendar.getInstance();
                    hasta.setTime(filtro.getCalendarValue().getTime());
                    hasta.add(Calendar.DAY_OF_YEAR, 1);
                    hasta = Util.getFecha(hasta);
                    query.setParameter(filtro.getName() + "desde", filtro.getCalendarValue());
                    query.setParameter(filtro.getName() + "hasta", hasta);
                }
                else
                    query.setParameter(filtro.getName().replace(".",""), tipoParameter(filtro.getType()).replace(":param", filtro.getFilter()));
            }
    }

    private String getType(String fieldsString) throws ClassNotFoundException, SecurityException {
        //fieldsString = fieldsString.replace(".", "-");
        String[] fields = fieldsString.split("\\.");
        Boolean original = true;
        Class cl = Class.forName(clase);
        Field[] fls = cl.getDeclaredFields();
        boolean hasSuperClass;
        Class superClass = cl;
        do{
            hasSuperClass = false;

            if(fields.length == 0) {
                Field field = null;
                try {
                    field = superClass.getDeclaredField(fieldsString);
                    return field.getType().getName();
                } catch (NoSuchFieldException e) {
                    //e.printStackTrace();
                }
            }

            Integer i = 0;
            Class relacionada = superClass;
            for(String f: fields) {
                Field fl = null;
                try {
                    fl = relacionada.getDeclaredField(f);
                    relacionada = fl.getType();
                    if(i.equals(fields.length - 1)) {
                        return fl.getType().getName();
                    }
                } catch (NoSuchFieldException e) {
                    //e.printStackTrace();
                }
                i++;
            }

            superClass = superClass.getSuperclass();
            if(!superClass.equals(Object.class))
                hasSuperClass = true;
        }while(hasSuperClass);
        return "";
    }

    private String tipoOperador(String tipo) {
        switch(tipo) {
            case "contains":
                return "like";
            case "between":
                return "between";
        }
        return "=";
    }

    private String tipoParameter(String tipo){
        return tipoParameter(tipo, null);
    }

    private String tipoParameter(String tipo, String nombre) {
        switch(tipo) {
            case "contains":
                return "%:param%";
            case "between":
                nombre = nombre.replace(".", "");
                return ":" + nombre + "desde AND :" + nombre + "hasta";
        }
        return ":param";
    }
}
