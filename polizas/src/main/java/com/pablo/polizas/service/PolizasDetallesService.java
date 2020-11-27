package com.pablo.polizas.service;

import com.pablo.polizas.exception.IdEntityNotFoundException;
import com.pablo.polizas.model.PolizasDetalles;
import com.pablo.polizas.model.PolizasDetallesPk;
import com.pablo.polizas.model.PolizasPk;
import com.pablo.polizas.repository.PolizasDetallesRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PolizasDetallesService {

    @Autowired
    PolizasDetallesRepository polizasDetallesRepository;

    @Autowired
    SaldosRemoteClient saldosRemoteClient;

    private PolizasDetalles exists(PolizasDetallesPk polizasDetallesPk) {
        return polizasDetallesRepository.findById(polizasDetallesPk)
                .orElseThrow(() -> IdEntityNotFoundException.from(polizasDetallesPk.toString(), PolizasDetalles.class.getSimpleName()) );
    }

    public PolizasDetalles findById(PolizasDetallesPk polizasDetallesPk){
        return exists(polizasDetallesPk);
    }

    public PolizasDetalles save(PolizasDetalles polizasDetalles){
        return polizasDetallesRepository.save(polizasDetalles);
    }

    public PolizasDetalles update(PolizasDetalles polizasDetalles){
        Optional<PolizasDetalles> optional = polizasDetallesRepository.findById(polizasDetalles.getPk());
        if(optional.isPresent()){
            PolizasDetalles entity = optional.get();
            BeanUtils.copyProperties(polizasDetalles, entity);
            return entity;
        }
        return save(polizasDetalles);
    }

    public List<PolizasDetalles> save(List<PolizasDetalles> polizasDetalles, String authToken){
        polizasDetalles.stream().forEach(p -> {
                p = update(p);
                saldosRemoteClient.addSaldo(p.getCuenta(), p.getEmpresaId(), p.getEjercicio(), p.getPeriodo(), p.getCargo(), p.getAbono(), authToken);
        });
        return polizasDetalles;
    }

    public void delete(PolizasDetallesPk polizasDetallesPk){
        polizasDetallesRepository.deleteById(polizasDetallesPk);
    }

    public void deleteByPoliza(PolizasPk polizasPk){
        polizasDetallesRepository.deleteByEmpresaIdAndTipoIdAndEjercicioAndPeriodoAndNumero(
                polizasPk.getEmpresaId(),
                polizasPk.getTipoId(),
                polizasPk.getEjercicio(),
                polizasPk.getPeriodo(),
                polizasPk.getNumero());
    }

    public List<PolizasDetalles> find(Integer empresaId, Integer tipoId, Integer numero, Integer ejercicio, Integer periodo){
        return polizasDetallesRepository.findByPolizasPk(empresaId, tipoId, numero, ejercicio, periodo);
    }

    public List<PolizasDetalles> find(Integer empresaId, String cuenta, Calendar from, Calendar to, Integer page, Integer size){
        Pageable pageable = PageRequest.of(page, size);
        return polizasDetallesRepository.findAuxiliar(empresaId, cuenta, from, to, pageable).toList();
    }
}
