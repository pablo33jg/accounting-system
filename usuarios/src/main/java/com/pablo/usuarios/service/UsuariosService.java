package com.pablo.usuarios.service;

import com.pablo.usuarios.exception.DescriptionEntityNotFoundException;
import com.pablo.usuarios.exception.DuplicateEntityException;
import com.pablo.usuarios.exception.IdEntityNotFoundException;
import com.pablo.usuarios.model.Usuarios;
import com.pablo.usuarios.repository.UsuariosRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

@Service
@Transactional
public class UsuariosService {

    @Autowired
    UsuariosRepository usuariosRepository;

    public Usuarios findByUserName(String userName){
        return usuariosRepository.findByUserName(userName)
                .orElseThrow(() -> DescriptionEntityNotFoundException.from(userName, Usuarios.class.getSimpleName()));
    }

    public Usuarios findById(Integer id){
        return usuariosRepository.findById(id)
                .orElseThrow(() -> IdEntityNotFoundException.from(id, Usuarios.class.getSimpleName()));
    }

    public void save(Usuarios usuario){
        isDuplicated(usuario);
        usuariosRepository.save(usuario);
    }

    public void update(Usuarios usuario){
        isDuplicated(usuario);
        Usuarios entity = findById(usuario.getId());
        BeanUtils.copyProperties(usuario, entity);

    }

    private void isDuplicated(Usuarios usuario){
        AtomicBoolean isDuplicated = new AtomicBoolean();
        usuariosRepository.findByUserName(usuario.getUserName())
                .ifPresent(u -> {
                    if(!u.getId().equals(usuario.getId()))
                        isDuplicated.set(true);
                });
        if(isDuplicated.get())
            throw DuplicateEntityException.from(usuario.getUserName(), Usuarios.class.getSimpleName());
    }
}
