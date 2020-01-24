package com.pablo.saldos.repository;

import com.pablo.saldos.model.Saldos;
import com.pablo.saldos.model.SaldosPk;
import org.springframework.data.repository.CrudRepository;

public interface UtilDao extends CrudRepository<Saldos, SaldosPk>, UtilDaoCustom {

}
