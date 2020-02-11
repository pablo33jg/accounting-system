package com.pablo.polizas.repository;

import com.pablo.polizas.model.Polizas;
import org.springframework.data.repository.CrudRepository;

public interface UtilDao extends CrudRepository<Polizas, Integer>, UtilDaoCustom {

}
