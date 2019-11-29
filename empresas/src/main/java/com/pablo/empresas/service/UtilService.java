package com.pablo.empresas.service;

import com.pablo.empresas.repository.UtilDao;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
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
}
