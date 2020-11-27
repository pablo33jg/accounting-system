package com.pablo.polizas.repository;

import com.pablo.polizas.model.PolizasDetalles;
import com.pablo.polizas.model.PolizasDetallesPk;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Calendar;
import java.util.List;

public interface PolizasDetallesRepository extends JpaRepository<PolizasDetalles, PolizasDetallesPk> {

    @Query("FROM PolizasDetalles polizasDetalles WHERE empresaId = :empresaId AND tipoId = :tipoId AND numero = :numero AND ejercicio = :ejercicio AND periodo = :periodo")
    List<PolizasDetalles> findByPolizasPk(
            @Param("empresaId")Integer empresaId,
            @Param("tipoId")Integer almacenId,
            @Param("numero")Integer numero,
            @Param("ejercicio")Integer ejercicio,
            @Param("periodo")Integer periodo
    );

    @Query("FROM PolizasDetalles polizasDetalles WHERE empresaId = :empresaId AND cuenta = :cuenta AND fecha between :from AND :to")
    Page<PolizasDetalles> findAuxiliar(
            @Param("empresaId")Integer empresaId,
            @Param("cuenta")String cuenta,
            @Param("from") Calendar from,
            @Param("to")Calendar to,
            Pageable pageable
    );

    void deleteByEmpresaIdAndTipoIdAndEjercicioAndPeriodoAndNumero(Integer empresaId, Integer tipoId, Integer ejercicio, Integer periodo, Integer numero);
}
