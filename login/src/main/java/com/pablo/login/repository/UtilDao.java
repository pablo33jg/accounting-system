package com.pablo.login.repository;

import com.pablo.login.model.Usuarios;
import org.springframework.data.repository.CrudRepository;

public interface UtilDao extends CrudRepository<Usuarios, Integer>, UtilDaoCustom {

}
