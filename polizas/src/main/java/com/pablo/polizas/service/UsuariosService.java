package com.pablo.polizas.service;

import com.pablo.polizas.model.UsuariosBean;
import com.pablo.polizas.util.JwtTokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.LinkedList;

@Service
public class UsuariosService implements UserDetailsService {

    @Autowired
    JwtTokenUtil jwtTokenUtil;

    public UserDetails loadUserByUsername(String token){
        UsuariosBean usuario = jwtTokenUtil.getClaim(token);
        return new User(usuario.getUserName(), "", new LinkedList<>());
    }
}
