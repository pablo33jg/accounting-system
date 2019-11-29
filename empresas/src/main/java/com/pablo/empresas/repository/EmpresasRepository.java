package com.pablo.empresas.repository;

import com.pablo.empresas.model.Empresas;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface EmpresasRepository extends CrudRepository<Empresas, Integer>, CustomRepository<Empresas> {

    @Query("FROM Empresas empresas WHERE partnerId = :id")
    List<Empresas> findPartners(@Param("id")Integer id);

    @Query("FROM Empresas empresas WHERE rfc = :rfc")
    Optional<Empresas> findByRfc(@Param("rfc")String rfc);

    @Query("FROM Empresas empresas WHERE nombre = :nombre")
    Optional<Empresas> findByNombre(@Param("nombre") String nombre);
}
