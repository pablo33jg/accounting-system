package com.pablo.polizas.repository;

import com.pablo.polizas.util.Util;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;

public class UtilDaoImpl implements UtilDaoCustom{

    @PersistenceContext
    private EntityManager em;

    public Calendar getDate(){
        String queryString = "SELECT GETDATE() AS Fecha";
        Query query = em.createNativeQuery(queryString);
        //query.("Fecha", CalendarType.INSTANCE);
        Calendar calendar = Calendar.getInstance();
        try {
            Timestamp t = (Timestamp) query.getSingleResult();
            Date d = new Date(t.getTime());
            calendar.setTime(d);
        }catch(Exception e){
            e.printStackTrace();
            throw new NullPointerException("No se puede leer la fecha");
        }
        return calendar;
    }

    public Calendar getCurrentDate(){
        return Util.getFecha(getDate());
    }

    public Calendar getCurrentDateTime(){
        return getDate();
    }

    public LocalDateTime now(){
        String queryString = "SELECT GETDATE() AS Fecha";
        Query query = em.createNativeQuery(queryString);
        Timestamp t = (Timestamp) query.getSingleResult();
        //Date d = new Date(t.getTime());
        return Instant.ofEpochMilli(t.getTime())
                .atZone(ZoneId.of("America/Mexico_City"))
                .toLocalDateTime();
    }
}
