package com.pablo.cuentas.service;

import com.pablo.cuentas.exception.DescriptionEntityNotFoundException;
import com.pablo.cuentas.exception.DuplicatedEntityException;
import com.pablo.cuentas.exception.HasSubLevelsException;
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
    UtilDao utilDao;

    private Cuentas exists(CuentasPk cuentasPk){
        return cuentasRepository.findById(cuentasPk)
                .orElseThrow(() -> DescriptionEntityNotFoundException.from(cuentasPk.getCuenta(), Cuentas.class.getSimpleName()));
    }

    private void isDuplicated(Cuentas cuenta){
        Optional<Cuentas> optional = cuentasRepository.findByNombre(cuenta.getNombre());
        if(optional.isPresent() && !optional.get().equals(cuenta))
            throw DuplicatedEntityException.from(cuenta.getCuenta(), Cuentas.class.getSimpleName());
    }

    public Cuentas findById(CuentasPk cuentasPk){
        return exists(cuentasPk);
    }

    public List<Cuentas> findFirstLevel(){
        return cuentasRepository.findFirstLevel();
    }

    public List<Cuentas> findNextLevel(CuentasPk cuentaPadre){
        return cuentasRepository.findNexLevel(cuentaPadre.getCuenta(), cuentaPadre.getEmpresaId());
    }

    public Cuentas save(Cuentas cuentas){
        isDuplicated(cuentas);
        Calendar fecha = utilDao.getCurrentDateTime();
        cuentas.setFechaCreacion(fecha);
        cuentas.setFechaActualizacion(fecha);
        //Aqui se crean los saldos para todos los periodos del mes con el servicio de saldos
        return cuentasRepository.save(cuentas);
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

    public List<Cuentas> findNextLdevel(CuentasPk cuentasPk){
        return cuentasRepository.findNexLevel(cuentasPk.getCuenta(), cuentasPk.getEmpresaId());
    }

    public Boolean hasSubLevels(CuentasPk cuentasPk){
        if(findNextLdevel(cuentasPk).size() > 0)
            return true;
        return false;
    }

    public void delete(CuentasPk cuentasPk){
        if(hasSubLevels(cuentasPk))
            throw HasSubLevelsException.from(cuentasPk.getCuenta());
        //verificar que no tenga polizas o saldos en el ejercicio
        cuentasRepository.deleteById(cuentasPk);
    }
}
