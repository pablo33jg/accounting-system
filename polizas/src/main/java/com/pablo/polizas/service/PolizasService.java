package com.pablo.polizas.service;

import com.pablo.polizas.exception.IdEntityNotFoundException;
import com.pablo.polizas.model.ConsecutivosPk;
import com.pablo.polizas.model.Polizas;
import com.pablo.polizas.model.PolizasPk;
import com.pablo.polizas.repository.ConsecutivosRepository;
import com.pablo.polizas.repository.PolizasRepository;
import com.pablo.polizas.repository.UtilDao;
import com.pablo.polizas.util.FiltroWrapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Calendar;
import java.util.List;

@Service
@Transactional
public class PolizasService {

    @Autowired
    PolizasRepository polizasRepository;

    @Autowired
    PolizasDetallesService polizasDetallesSevice;

    @Autowired
    ConsecutivosService consecutivosService;

    @Autowired
    UtilDao utilDao;

    @Autowired
    private ConsecutivosRepository consecutivosRepository;

    private Polizas exists(PolizasPk polizasPk){
        return polizasRepository.findById(polizasPk)
                .orElseThrow(() -> IdEntityNotFoundException.from(polizasPk.toString(), Polizas.class.getSimpleName()));
    }

    public Polizas findByPk(PolizasPk polizasPk){
        return exists(polizasPk);
    }

    public List<Polizas> find(Integer empresaId, Calendar from, Calendar to, Integer page, Integer size){
        Pageable pageable = PageRequest.of(page, size);
        return polizasRepository.findByRango(empresaId, from, to, pageable).toList();
    }

    public List<Polizas> find(Integer empresaId, Integer tipoId, Integer ejercicio, Integer periodo, Integer page, Integer size){
        Pageable pageable = PageRequest.of(page, size);
        return polizasRepository.findByPeriodo(empresaId, tipoId, ejercicio, periodo, pageable).toList();
    }

    public Polizas save(Polizas polizas, String authToken){
        polizas.setFechaModificacion(utilDao.now());
        polizas.setFechaCreacion(polizas.getFechaModificacion());
        //Long numero = polizasRepository.max(polizas.getEmpresaId(), polizas.getTipoId(), polizas.getEjercicio(), polizas.getPeriodo());
        Integer numero = consecutivosService.findById(
                ConsecutivosPk.builder()
                .empresaId(polizas.getEmpresaId())
                .tipoId(polizas.getTipoId())
                .ejercicio(polizas.getEjercicio())
                .periodo(polizas.getPeriodo())
                .build());
        polizas.setNumero(numero);
        polizas.setPoliza(polizas.getPoliza() + numero);
        polizas.getPolizasDetalles().stream().forEach(d -> d.setNumero(numero));
        polizas.setPolizasDetalles(polizasDetallesSevice.save(polizas.getPolizasDetalles(), authToken));
        polizas = polizasRepository.save(polizas);
        return polizas;
    }

    public Polizas update(Polizas polizas, String authToken){
        Polizas entity = exists(polizas.getPk());
        BeanUtils.copyProperties(polizas, entity, "usaurioId", "fechaCreacion");
        entity.setFechaModificacion(utilDao.now());
        entity.setPolizasDetalles(polizasDetallesSevice.save(entity.getPolizasDetalles(), authToken));
        return entity;
    }

    public List<Polizas> find(FiltroWrapper filtro) throws NoSuchFieldException, ClassNotFoundException {
        return polizasRepository.findPage(filtro);
    }

    public Long count(FiltroWrapper filtro) throws NoSuchFieldException, ClassNotFoundException {
        return polizasRepository.countAll(filtro);
    }

    public void delete(PolizasPk polizasPk){
        polizasDetallesSevice.deleteByPoliza(polizasPk);
        polizasRepository.deleteById(polizasPk);
    }
}
