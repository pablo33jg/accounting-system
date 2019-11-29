package com.pablo.empresas.repository;

import com.pablo.empresas.model.Empresas;
import org.springframework.data.repository.CrudRepository;

public interface UtilDao extends CrudRepository<Empresas, Integer>, UtilDaoCustom {

}
