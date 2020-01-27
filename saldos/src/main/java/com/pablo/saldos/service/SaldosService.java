package com.pablo.saldos.service;

import com.pablo.saldos.model.CuentasBean;
import com.pablo.saldos.model.Saldos;
import com.pablo.saldos.model.SaldosPk;
import com.pablo.saldos.repository.SaldosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class SaldosService {

    @Autowired
    SaldosRepository saldosRepository;

    @Autowired
    CuentasRemoteCliente cuentasRemoteCliente;

    private Saldos exists(String cuenta, Integer empresaId, Integer ejercicio, Integer periodo){
        return saldosRepository.findById(SaldosPk.builder().cuenta(cuenta).empresaId(empresaId).ejercicio(ejercicio).periodo(periodo).build())
                .orElseGet(() -> create(cuenta, empresaId, ejercicio, periodo));
    }

    private Saldos create(String cuenta, Integer empresaId, Integer ejercicio, Integer periodo){
        Saldos saldos = Saldos.builder()
                .cuenta(cuenta)
                .empresaId(empresaId)
                .ejercicio(ejercicio)
                .periodo(periodo)
                .cargo(0d)
                .abono(0d).build();
        return save(saldos);
    }

    public Saldos save(Saldos saldos){
        return saldosRepository.save(saldos);
    }

    public void update(String cuenta, Integer empresaId, Integer ejercicio, Integer periodo, Double importe, Boolean esCargo, String authToken){
        CuentasBean cuentas = cuentasRemoteCliente.getByCuenta(cuenta, empresaId, authToken);
        Saldos saldos = exists(cuenta, empresaId, ejercicio, periodo);
        if(esCargo)
            saldos.setCargo(saldos.getCargo() + importe);
        else
            saldos.setAbono(saldos.getAbono() + importe);
        if(!cuentas.getEsInicial())
            update(cuentas.getCuentaPadre(), empresaId, ejercicio, periodo, importe, esCargo, authToken);
    }

    public List<Saldos> findByEjercicio(String cuenta, Integer ejercicio){
        return saldosRepository.findByEjercicio(cuenta, ejercicio);
    }

    public Saldos findByEjercicioPeriodo(String cuenta, Integer empresaId, Integer ejercicio, Integer periodo){
        return exists(cuenta, empresaId, ejercicio, periodo);
    }

    public List<Saldos> findByEjercicioAndPeriodo(Integer ejercicio, Integer periodo){
        return saldosRepository.findByEjercicioPeriodo(ejercicio, periodo);
    }

    public CuentasBean findCuenta(String cuenta, Integer empresaId, String authToken){
        return cuentasRemoteCliente.findByCuentaId(cuenta, empresaId, authToken);
    }

    public void delete(String cuenta, Integer empresaId, Integer ejercicio, Integer periodo){
        saldosRepository.deleteById(SaldosPk.builder()
                .cuenta(cuenta)
                .empresaId(empresaId)
                .ejercicio(ejercicio)
                .periodo(periodo)
                .build());
    }
}
