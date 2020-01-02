package com.pablo.empresas.util;

import org.springframework.stereotype.Component;

import javax.persistence.Query;
import java.lang.reflect.Field;

@Component
public class SqlFactory {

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
                where += createSentence(filtro);//filtro.getName() + " " + tipoOperador(filtro.getType()) + " :" + filtro.getName().replace(".", "");
            }
        if(!where.isEmpty())
            where = " WHERE " + where;
        return where;
    }

    private String createSentence(Filtro filtro){
        String sentence = filtro.getName();
        if(filtro.getFilterType().equals("number") || filtro.getFilterType().equals("date")){
            sentence = conditionsSentence(filtro);
        }
        if(filtro.getFilterType().equals("text")){
            sentence = filtro.getName() + " " + tipoOperador(filtro.getType()) + ":" + filtro.getName().replace(".", "");
        }
        return sentence;
    }

    private String conditionsSentence(Filtro filtro){
        String conditions = "";
        if(filtro.getType() == null) {
            Boolean moreOptions = false;
            for(Filtro condition: filtro.getCondiciones()){
                if(moreOptions)
                    conditions += " " + filtro.getOperator() + " ";
                if(condition.getType().equals("inRange"))
                    conditions += filtro.getName() + " " + tipoOperador(condition.getType()) + " :" + nameWithoutDot(filtro.getName()) + "From" + condition.getName() + " AND :" + nameWithoutDot(filtro.getName()) + "To" + condition.getName();
                else
                    conditions += filtro.getName() + " " + tipoOperador(condition.getType()) + ":" + filtro.getName().replace(".", "") + condition.getName();
                moreOptions = true;
            }
        }else{
            if(filtro.getType().equals("inRange")){
                conditions += filtro.getName() + " " + tipoOperador(filtro.getType()) + " :" + nameWithoutDot(filtro.getName()) + "From AND :" + nameWithoutDot(filtro.getName()) + "To";
            }else
                conditions += filtro.getName() + " " + tipoOperador(filtro.getType()) + " :" + nameWithoutDot(filtro.getName());
        }
        return conditions;
    }

    public void setParametersWhere(Query query) throws ClassNotFoundException, NoSuchFieldException, SecurityException {
        if (filtroWrapper.getFiltros() != null)
            for (Filtro filtro : filtroWrapper.getFiltros()) {
                if (filtro.getType() == null) {
                    for(Filtro condition: filtro.getCondiciones()){
                        if (condition.getType().equals("inRange")) {
                            setParameter(nameWithoutDot(filtro.getName()) + "From" + condition.getName(), filtro.getName(), condition, query);
                            setParameter(nameWithoutDot(filtro.getName()) + "To" + condition.getName(), filtro.getName(), condition, query, true);
                        }else{
                            setParameter(nameWithoutDot(filtro.getName()) + condition.getName(), filtro.getName(), condition, query);
                        }
                    }
                } else {
                    if (filtro.getType().equals("inRange")) {
                        setParameter(nameWithoutDot(filtro.getName()) + "From", filtro.getName(), filtro, query);
                        setParameter(nameWithoutDot(filtro.getName()) + "To", filtro.getName(), filtro, query, true);
                    }else
                        setParameter(nameWithoutDot(filtro.getName()), filtro.getName(), filtro, query);
                }
            }
    }

    private void setParameter(String name, String nameFiltro, Filtro filtro, Query query) throws ClassNotFoundException {
        setParameter(name, nameFiltro, filtro, query, false);
    }

    private void setParameter(String name, String nameFiltro, Filtro filtro, Query query, Boolean isTo) throws ClassNotFoundException {
        String type = getType(nameFiltro);
        if(type.endsWith("Long")){
            if(isTo)
                query.setParameter(name, filtro.getDouble(filtro.getFilterTo()));
            else
                query.setParameter(name, filtro.getDouble(filtro.getFilter()));
        }
        else if(type.endsWith("Integer")){
            if(isTo)
                query.setParameter(name, filtro.getInteger(filtro.getFilterTo()));
            else
                query.setParameter(name, filtro.getInteger(filtro.getFilter()));
        }
        else if(type.endsWith("Boolean"))
            query.setParameter(name, filtro.getBoolean(filtro.getFilter()));
        else if(type.endsWith("Double")){
            if(isTo)
                query.setParameter(name, filtro.getDouble(filtro.getFilterTo()));
            else
                query.setParameter(name, filtro.getDouble(filtro.getFilter()));
        }
        else if(type.endsWith("Calendar")){
            if(isTo)
                query.setParameter(name, filtro.getCalendar(filtro.getDateTo()));
            else
                query.setParameter(name, filtro.getCalendar(filtro.getDateFrom()));
        }
        else
            query.setParameter(name, tipoParameter(filtro.getType()).replace(":param", filtro.getFilter()));
    }

    private String nameWithoutDot(String name){
        return name.replace(".", "");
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
            case "equals":
                return "=";
            case "lessThan":
                return "<";
            case "lessThanOrEqual":
                return "<=";
            case "greaterThan":
                return ">";
            case "greaterThanOrEqual":
                return ">=";
            case "inRange":
                return " BETWEEN ";
        }
        return "=";
    }

    private String tipoParameter(String tipo) {
        switch(tipo) {
            case "contains":
                return "%:param%";
        }
        return ":param";
    }
}
