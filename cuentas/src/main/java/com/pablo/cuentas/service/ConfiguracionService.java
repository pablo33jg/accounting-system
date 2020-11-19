package com.pablo.cuentas.service;

import com.pablo.cuentas.exception.IdEntityNotFoundException;
import com.pablo.cuentas.model.Configuracion;
import com.pablo.cuentas.repository.ConfiguracionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Service
@Transactional
public class ConfiguracionService {

    @Autowired
    private ConfiguracionRepository configuracionRepository;

    public Configuracion find(Integer empresaId){
        return configuracionRepository.findById(empresaId)
                .orElseThrow(() -> IdEntityNotFoundException.from(empresaId, Configuracion.class.getSimpleName()));
    }
}
