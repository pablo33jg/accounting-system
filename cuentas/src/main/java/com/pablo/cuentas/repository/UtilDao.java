package com.pablo.cuentas.repository;

import com.pablo.cuentas.model.Cuentas;
import org.springframework.data.repository.CrudRepository;

public interface UtilDao extends CrudRepository<Cuentas, Integer>, UtilDaoCustom {

}
