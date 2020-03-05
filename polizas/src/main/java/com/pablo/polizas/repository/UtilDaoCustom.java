package com.pablo.polizas.repository;

import java.time.LocalDateTime;
import java.util.Calendar;

public interface UtilDaoCustom {

    Calendar getCurrentDate();

    Calendar getCurrentDateTime();

    LocalDateTime now();
}
