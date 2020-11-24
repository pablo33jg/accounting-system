package com.pablo.service;

import com.pablo.JwtTokenUtil;
import com.pablo.model.UsuariosBean;
import io.micronaut.security.authentication.UserDetails;

import javax.inject.Inject;
import javax.inject.Singleton;
import java.util.LinkedList;

@Singleton
public class UsuariosService {

    @Inject
    JwtTokenUtil jwtTokenUtil;

    public UserDetails loadUserByUsername(String token){
        UsuariosBean usuario = jwtTokenUtil.getClaim(token);
        return new UserDetails(usuario.getUserName(), new LinkedList<>());
    }
}
