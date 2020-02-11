package com.pablo.polizas.repository;

import com.pablo.polizas.model.Polizas;
import com.pablo.polizas.util.FiltroWrapper;

import java.util.List;

public interface PolizasCustomRepository {

    Long max(Integer empresaId, Integer tipoId, Integer ejercicio, Integer periodo);

    List<Polizas> findPage(FiltroWrapper filtros) throws NoSuchFieldException, ClassNotFoundException;

    Long countAll(FiltroWrapper filtros) throws NoSuchFieldException, ClassNotFoundException;
}
