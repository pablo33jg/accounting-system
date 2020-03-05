package com.pablo.polizas.service;

import com.pablo.polizas.repository.UtilDao;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.Calendar;

@Service
@Transactional
public class UtilService {

    private final UtilDao utilDao;

    public UtilService(UtilDao utilDao){
        this.utilDao = utilDao;
    }

    public Calendar getCurrentDate(){
        return utilDao.getCurrentDate();
    }

    public Calendar getCurrentDateTime(){
        return utilDao.getCurrentDateTime();
    }

    public LocalDateTime now(){
        return utilDao.now();
    }
}
