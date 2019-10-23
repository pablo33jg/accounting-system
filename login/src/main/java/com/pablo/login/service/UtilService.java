package com.pablo.login.service;

import com.pablo.login.repository.UtilDao;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
