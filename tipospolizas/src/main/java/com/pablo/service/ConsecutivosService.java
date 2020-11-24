package com.pablo.service;

import com.pablo.model.Consecutivos;
import com.pablo.repository.ConsecutivosRepository;
import io.micronaut.transaction.annotation.ReadOnly;

import javax.inject.Inject;
import javax.inject.Singleton;
import javax.transaction.Transactional;

@Singleton
public class ConsecutivosService {

    @Inject
    ConsecutivosRepository consecutivosRepository;

    @Transactional
    public Integer findById(Integer empresaId){
        Consecutivos consecutivos = consecutivosRepository.findById(empresaId)
                .orElseGet(() -> save(empresaId));
        Integer next = consecutivos.getConsecutivo();
        consecutivos.setConsecutivo(next + 1);
        consecutivosRepository.flush();
        return next;
    }

    @Transactional
    public Consecutivos save(Integer empresaId){
        return consecutivosRepository.save(Consecutivos.builder().empresaId(empresaId).consecutivo(1).build());
    }
}
