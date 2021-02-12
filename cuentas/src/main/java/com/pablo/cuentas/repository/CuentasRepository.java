package com.pablo.cuentas.repository;

import com.pablo.cuentas.model.Cuentas;
import com.pablo.cuentas.model.CuentasPk;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CuentasRepository extends JpaRepository<Cuentas, CuentasPk>{

    @Query("FROM Cuentas cuentas WHERE esInicial = 1 AND empresaId = :empresaId")
    List<Cuentas> findFirstLevel(@Param("empresaId")Integer empresaId);

    @Query("FROM Cuentas cuentas WHERE cuentaPadre = :cuentaPadre AND empresaId = :empresaId")
    List<Cuentas> findNexLevel(
            @Param("cuentaPadre") String cuentaPadre,
            @Param("empresaId")Integer empresaId);

    @Query("FROM Cuentas cuentas WHERE nombre = :nombre AND empresaId = :empresaId")
    Optional<Cuentas> findByNombre(@Param("nombre") String nombre, @Param("empresaId") Integer empresaId);

    @Query("FROM Cuentas cuentas WHERE cuenta like %:cuenta% and empresaId = :empresaId")
    List<Cuentas> findByCuenta(@Param("cuenta")String cuenta, @Param("empresaId")Integer empresaId);
}
