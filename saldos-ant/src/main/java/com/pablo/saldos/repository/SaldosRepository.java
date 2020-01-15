package com.pablo.saldos.repository;

import com.pablo.saldos.model.Saldos;
import com.pablo.saldos.model.SaldosPk;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SaldosRepository extends JpaRepository<Saldos, SaldosPk> {

    @Query("FROM Saldos saldos WHERE ejercicio = :ejercicio AND cuenta = :cuenta")
    List<Saldos> findByEjercicio(
            @Param("cuenta")String cuenta,
            @Param("ejercicio")Integer ejercicio
    );

    @Query("FROM Saldos saldos WHERE ejercicio = :ejercicio AND periodo = :periodo")
    List<Saldos> findByEjercicioPeriodo(
            @Param("ejercicio")Integer ejercicio,
            @Param("periodo")Integer periodo
    );
}
