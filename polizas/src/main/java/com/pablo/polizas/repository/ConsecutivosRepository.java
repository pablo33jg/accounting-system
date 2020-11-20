package com.pablo.polizas.repository;

import com.pablo.polizas.model.Consecutivos;
import com.pablo.polizas.model.ConsecutivosPk;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsecutivosRepository extends JpaRepository<Consecutivos, ConsecutivosPk> {
}
