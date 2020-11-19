package com.pablo.cuentas.repository;

import com.pablo.cuentas.model.Configuracion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConfiguracionRepository extends JpaRepository<Configuracion, Integer> {
}
