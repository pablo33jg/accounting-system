package com.cappdi.control.repository;

import com.cappdi.control.model.Usuarios;
import org.springframework.data.repository.CrudRepository;

public interface UtilDao extends CrudRepository<Usuarios, Integer>, UtilDaoCustom {

}
