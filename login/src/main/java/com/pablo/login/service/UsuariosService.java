package com.pablo.login.service;

import com.pablo.login.exception.DescriptionEntityNotFoundException;
import com.pablo.login.exception.EntityDuplicatedException;
import com.pablo.login.exception.IdEntityNotFoundException;
import com.pablo.login.model.Usuarios;
import com.pablo.login.repository.UsuariosRepository;
import com.pablo.login.repository.UtilDao;
import com.pablo.login.util.FiltroWrapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Calendar;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UsuariosService implements UserDetailsService {

    @Autowired
    UsuariosRepository usuariosRepository;

    @Autowired
    UtilDao utilDao;

    private Usuarios exists(Integer id){
        return usuariosRepository.findById(id)
                .orElseThrow(() -> IdEntityNotFoundException.from(id, Usuarios.class.getSimpleName()));
    }

    private void isDuplicate(Usuarios usuarios){
        Optional<Usuarios> optional = usuariosRepository.findByUserName(usuarios.getUserName());
        if(optional.isPresent() && !optional.get().equals(usuarios)){
            throw EntityDuplicatedException.from(usuarios.getUserName(), Usuarios.class.getSimpleName());
        }
    }

    public Usuarios findByUserName(String userName){
        return usuariosRepository.findByUserName(userName).
                orElseThrow(() -> DescriptionEntityNotFoundException.from(userName, Usuarios.class.getSimpleName()));
    }

    public UserDetails loadUserByUsername(String userName){
        Usuarios usuario = findByUserName(userName);
        return new User(usuario.getUserName(), usuario.getPwd(), new LinkedList<>());
    }

    public Usuarios findById(Integer id){
        return exists(id);
    }

    public List<Usuarios> findPageData(FiltroWrapper filtros) throws NoSuchFieldException, ClassNotFoundException {
        return usuariosRepository.findPage(filtros);
    }

    public Long countAll(FiltroWrapper filtros) throws NoSuchFieldException, ClassNotFoundException {
        return usuariosRepository.countAll(filtros);
    }

    public Usuarios findByAuthToken(String authToken){
        return usuariosRepository.findByAuthToken(authToken)
                .orElseThrow(() -> DescriptionEntityNotFoundException.from(authToken, Usuarios.class.getSimpleName()));
    }

    public Usuarios save(Usuarios usuarios){
        isDuplicate(usuarios);
        Calendar fecha = utilDao.getCurrentDateTime();
        usuarios.setFechaCreacion(fecha);
        usuarios.setFechaActualizacion(fecha);
        return usuariosRepository.save(usuarios);
    }

    public Usuarios update(Usuarios usuarios){
        isDuplicate(usuarios);
        Usuarios entity = exists(usuarios.getId());
        BeanUtils.copyProperties(usuarios, entity, "creadoPorId", "fechaCracion");
        Calendar fecha = utilDao.getCurrentDateTime();
        entity.setFechaActualizacion(fecha);
        return entity;
    }
}
