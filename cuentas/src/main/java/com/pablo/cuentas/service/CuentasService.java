package com.pablo.cuentas.service;

import com.pablo.cuentas.exception.*;
import com.pablo.cuentas.model.Configuracion;
import com.pablo.cuentas.model.Cuentas;
import com.pablo.cuentas.model.CuentasPk;
import com.pablo.cuentas.repository.CuentasRepository;
import com.pablo.cuentas.repository.UtilDao;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CuentasService {

    @Autowired
    CuentasRepository cuentasRepository;

    @Autowired
    private ConfiguracionService configuracionService;

    @Autowired
    UtilDao utilDao;

    private Cuentas exists(CuentasPk cuentasPk){
        return cuentasRepository.findById(cuentasPk)
                .orElseThrow(() -> DescriptionEntityNotFoundException.from(cuentasPk.getCuenta(), Cuentas.class.getSimpleName()));
    }

    private void isDuplicated(Cuentas cuenta){
        Optional<Cuentas> optional = cuentasRepository.findByNombre(cuenta.getNombre(), cuenta.getEmpresaId());
        if(optional.isPresent()) {
            Cuentas entity = optional.get();
            if(!cuenta.getCuenta().equals(entity.getCuenta()))
                throw DuplicatedEntityException.from(cuenta.getCuenta(), Cuentas.class.getSimpleName());
        }
    }

    public Cuentas findById(CuentasPk cuentasPk){
        return exists(cuentasPk);
    }

    public List<Cuentas> findFirstLevel(Integer empresaId){
        return cuentasRepository.findFirstLevel(empresaId);
    }

    public List<Cuentas> findNextLevel(CuentasPk cuentaPadre){
        return cuentasRepository.findNexLevel(cuentaPadre.getCuenta(), cuentaPadre.getEmpresaId());
    }

    public Cuentas save(Cuentas cuentas){
        formatValidation(cuentas);
        if(!cuentas.getEsInicial())
            validateCuentaPadre(cuentas.getCuentaPadre(), cuentas.getEmpresaId());
        isDuplicated(cuentas);
        try{
            Cuentas entity = exists(cuentas.getPk());
            if(entity != null)
                throw DuplicatedEntityException.from(cuentas.getCuenta(), Cuentas.class.getSimpleName());
        }catch (DescriptionEntityNotFoundException e){

        }
        Calendar fecha = utilDao.getCurrentDateTime();
        cuentas.setFechaCreacion(fecha);
        cuentas.setFechaActualizacion(fecha);
        //Aqui se crean los saldos para todos los periodos del mes con el servicio de saldos
        return cuentasRepository.save(cuentas);
    }

    private void validateCuentaPadre(String cuentaPadre, Integer empresaId){
        Cuentas entity = exists(CuentasPk.builder().cuenta(cuentaPadre).empresaId(empresaId).build());
        if(entity.getEsDetalle())
            throw new CuentaPadreDetalleException(cuentaPadre);
    }

    private void formatValidation(Cuentas cuenta){
        Configuracion configuracion = configuracionService.find(cuenta.getEmpresaId());
        if(!configuracion.getLength().equals(cuenta.getCuenta().length()))
            throw new BadFormatException(cuenta.getCuenta());
    }

    public Cuentas update(Cuentas cuentas){
        isDuplicated(cuentas);
        if(!cuentas.getEsDetalle() && hasSubLevels(cuentas.getPk()))
            HasSubLevelsException.from(cuentas.getCuenta());
        Cuentas entity = exists(cuentas.getPk());
        BeanUtils.copyProperties(cuentas, entity, "creadoPorId", "fechaCreacion");
        Calendar fecha = utilDao.getCurrentDateTime();
        cuentas.setFechaActualizacion(fecha);
        return entity;
    }

    public Boolean hasSubLevels(CuentasPk cuentasPk){
        if(findNextLevel(cuentasPk).size() > 0)
            return true;
        return false;
    }

    public void delete(CuentasPk cuentasPk){
        if(hasSubLevels(cuentasPk))
            throw HasSubLevelsException.from(cuentasPk.getCuenta());
        //verificar que no tenga polizas o saldos en el ejercicio
        cuentasRepository.deleteById(cuentasPk);
    }

    public List<Cuentas> findByCuenta(String cuenta, Integer empresaId){
        return cuentasRepository.findByCuenta(cuenta, empresaId);
    }
}
