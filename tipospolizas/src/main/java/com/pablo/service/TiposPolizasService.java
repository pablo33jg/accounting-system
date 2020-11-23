package com.pablo.service;

import com.pablo.Utils;
import com.pablo.exception.DuplicateEntityException;
import com.pablo.exception.EntityNotFoundException;
import com.pablo.model.TiposPolizas;
import com.pablo.model.TiposPolizasPk;
import com.pablo.repository.TiposPolizasRepository;
import io.micronaut.data.annotation.AutoPopulated;
import io.micronaut.transaction.annotation.ReadOnly;
import jdk.jshell.execution.Util;

import javax.inject.Inject;
import javax.inject.Singleton;
import javax.transaction.Transactional;
import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Optional;

@Singleton
public class TiposPolizasService {

    @Inject
    private TiposPolizasRepository tiposPolizasRepository;

    @Inject
    private ConsecutivosService consecutivosService;

    @ReadOnly
    public TiposPolizas findById(TiposPolizasPk pk){
        return tiposPolizasRepository.findById(pk)
                .orElseThrow(() -> new EntityNotFoundException(pk));
    }

    @ReadOnly
    public List<TiposPolizas> findByEmpresaId(Integer empresaId){
        return tiposPolizasRepository.findByEmpresaId(empresaId);
    }

    private void isDuplicate(TiposPolizas tiposPolizas){
        Optional<TiposPolizas> optional = tiposPolizasRepository.findByTipoAndEmpresaId(tiposPolizas.getTipo(), tiposPolizas.getEmpresaId());
        if(optional.isPresent()){
            TiposPolizas entity = optional.get();
            if(!entity.getTipoId().equals(tiposPolizas.getTipoId()))
                throw new DuplicateEntityException(tiposPolizas.getTipo());
        }
    }

    @Transactional
    public TiposPolizas save(@NotNull TiposPolizas tiposPolizas){
        isDuplicate(tiposPolizas);
        tiposPolizas.setTipoId(consecutivosService.findById(tiposPolizas.getEmpresaId()));
        tiposPolizas.setTiposPolizasPk(TiposPolizasPk.builder().tipoId(tiposPolizas.getTipoId()).empresaId(tiposPolizas.getEmpresaId()).build());
        return tiposPolizasRepository.save(tiposPolizas);
    }

    @Transactional
    public TiposPolizas update(@NotNull TiposPolizas tiposPolizas){
        isDuplicate(tiposPolizas);
        tiposPolizas.setTiposPolizasPk(TiposPolizasPk.builder().tipoId(tiposPolizas.getTipoId()).empresaId(tiposPolizas.getEmpresaId()).build());
        TiposPolizas entity = findById(tiposPolizas.getTiposPolizasPk());
        Utils.copy(tiposPolizas, entity, true);
        return entity;
    }

    @Transactional
    public void delete(@NotNull TiposPolizasPk pk){
        tiposPolizasRepository.deleteById(pk);
    }
}
