package com.pablo.saldos.service;

import com.pablo.saldos.model.CuentasBean;
import com.pablo.saldos.model.Saldos;
import com.pablo.saldos.model.SaldosPk;
import com.pablo.saldos.repository.SaldosRepository;
import org.hibernate.cfg.EJB3DTDEntityResolver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class SaldosService {

    @Autowired
    SaldosRepository saldosRepository;

    private Saldos exists(String cuenta, Integer ejercicio, Integer periodo){
        return saldosRepository.findById(SaldosPk.builder().cuenta(cuenta).ejercicio(ejercicio).periodo(periodo).build())
                .orElse(create(cuenta, ejercicio, periodo));
    }

    private Saldos create(String cuenta, Integer ejercicio, Integer periodo){
        Saldos saldos = Saldos.builder()
                .cuenta(cuenta)
                .ejercicio(ejercicio)
                .periodo(periodo)
                .cargo(0d)
                .abono(0d).build();
        return save(saldos);
    }

    public Saldos save(Saldos saldos){
        return saldosRepository.save(saldos);
    }

    public Saldos update(CuentasBean cuenta, Integer ejercicio, Integer periodo, Double importe, Boolean esCargo){
        Saldos saldos = exists(cuenta.getCuenta(), ejercicio, periodo);
        if(esCargo)
            saldos.setCargo(saldos.getCargo() + importe);
        else
            saldos.setAbono(saldos.getAbono() + importe);
        return saldos;
    }

    public List<Saldos> findByEjercicio(String cuenta, Integer ejercicio){
        return saldosRepository.findByEjercicio(cuenta, ejercicio);
    }

    public Saldos findByEjercicioPeriodo(String cuenta, Integer ejercicio, Integer periodo){
        return exists(cuenta, ejercicio, periodo);
    }

    public List<Saldos> findByEjercicioAndPeriodo(Integer ejercicio, Integer periodo){
        return saldosRepository.findByEjercicioPeriodo(ejercicio, periodo);
    }
}
