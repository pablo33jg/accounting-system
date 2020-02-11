package com.pablo.polizas.repository;

import com.pablo.polizas.model.Polizas;
import com.pablo.polizas.model.PolizasPk;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.Calendar;

public interface PolizasRepository extends CrudRepository<Polizas, PolizasPk>, PolizasCustomRepository {

    @Query("FROM Polizas polizas WHERE empresaId = :empresaId AND fecha BETWEEN :from AND :to")
    Page<Polizas> findByRango(
            @Param("empresaId")Integer empresaId,
            @Param("from")Calendar from,
            @Param("to")Calendar to,
            Pageable pageable
    );

    @Query("FROM Polizas polizas WHERE empresaId = :empresaId AND tipoId = :tipoId AND ejercicio = :ejercicio AND periodo = :periodo")
    Page<Polizas> findByPeriodo(
            @Param("empresaId")Integer empresaId,
            @Param("tipoId")Integer tipoId,
            @Param("ejercicio")Integer ejercicio,
            @Param("periodo")Integer periodo,
            Pageable pageable
    );
}
