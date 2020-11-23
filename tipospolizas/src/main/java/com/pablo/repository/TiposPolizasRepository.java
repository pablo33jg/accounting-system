package com.pablo.repository;

import com.pablo.model.TiposPolizas;
import com.pablo.model.TiposPolizasPk;
import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TiposPolizasRepository extends JpaRepository<TiposPolizas, TiposPolizasPk> {

    List<TiposPolizas> findByEmpresaId(Integer empresaId);

    Optional<TiposPolizas> findByTipoAndEmpresaId(String tipo, Integer empresaId);
}
