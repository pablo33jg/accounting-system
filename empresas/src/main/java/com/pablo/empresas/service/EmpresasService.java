package com.pablo.empresas.service;

import com.pablo.empresas.exception.DuplicatedEntityException;
import com.pablo.empresas.exception.IdEntityNotFoundException;
import com.pablo.empresas.model.Empresas;
import com.pablo.empresas.repository.EmpresasRepository;
import com.pablo.empresas.repository.UtilDao;
import com.pablo.empresas.util.FiltroWrapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EmpresasService {

    @Autowired
    EmpresasRepository empresasRepository;

    @Autowired
    UtilDao utilDao;

    private Empresas exists(Integer id){
        return empresasRepository.findById(id)
                .orElseThrow(() -> IdEntityNotFoundException.from(id, Empresas.class.getSimpleName()));
    }

    private void isDuplicated(Empresas empresas){
        if(!empresas.getRfc().equals("XAXX010101000")) {
            Optional<Empresas> optionalEmpresas = empresasRepository.findByRfc(empresas.getRfc());
            if (optionalEmpresas.isPresent() && !optionalEmpresas.get().equals(empresas))
                throw DuplicatedEntityException.from(empresas.getRfc(), Empresas.class.getSimpleName());
        }else{
            Optional<Empresas> optionalEmpresas = empresasRepository.findByNombre(empresas.getNombre());
            if (optionalEmpresas.isPresent() && !optionalEmpresas.get().equals(empresas))
                throw DuplicatedEntityException.from(empresas.getNombre(), Empresas.class.getSimpleName());
        }
    }

    public Empresas findById(Integer id){
        return exists(id);
    }

    public List<Empresas> findPartners(Integer id){
        return empresasRepository.findPartners(id);
    }

    public Empresas save(Empresas empresas){
        isDuplicated(empresas);
        Calendar fecha = utilDao.getCurrentDateTime();
        empresas.setFechaCreacion(fecha);
        empresas.setFechaActualizacion(fecha);
        return empresasRepository.save(empresas);
    }

    public Empresas update(Empresas empresas){
        isDuplicated(empresas);
        Empresas entity = exists(empresas.getId());
        BeanUtils.copyProperties(empresas, entity, "creadoPor", "fechaCreacion");
        Calendar fecha = utilDao.getCurrentDateTime();
        entity.setFechaActualizacion(fecha);
        return entity;
    }

    public void delete(Integer id){
        Empresas entity = exists(id);
        empresasRepository.delete(entity);
    }

    public List<Empresas> findPage(FiltroWrapper filtro) throws NoSuchFieldException, ClassNotFoundException {
        return empresasRepository.findPage(filtro);
    }

    public Long count(FiltroWrapper filtro) throws NoSuchFieldException, ClassNotFoundException {
        return empresasRepository.countAll(filtro);
    }
}
