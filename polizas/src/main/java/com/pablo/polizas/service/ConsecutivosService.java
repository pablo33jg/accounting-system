package com.pablo.polizas.service;

import com.pablo.polizas.model.Consecutivos;
import com.pablo.polizas.model.ConsecutivosPk;
import com.pablo.polizas.repository.ConsecutivosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Service
@Transactional
public class ConsecutivosService {

    @Autowired
    ConsecutivosRepository consecutivosRepository;

    public Integer findById(ConsecutivosPk pk){
        Consecutivos consecutivos = consecutivosRepository.findById(pk)
                .orElseGet(() -> save(pk));
        Integer next = consecutivos.getConsecutivo();
        consecutivos.setConsecutivo(next + 1);
        consecutivosRepository.flush();
        return next;
    }

    @Transactional
    public Consecutivos save(ConsecutivosPk pk){
        return consecutivosRepository.save(Consecutivos.builder().
                empresaId(pk.getEmpresaId())
                .tipoId(pk.getTipoId())
                .ejercicio(pk.getEjercicio())
                .periodo(pk.getPeriodo())
                .consecutivo(1).build());
    }
}
