package com.pablo.usuarios.repository;

import com.pablo.usuarios.model.Usuarios;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuariosRepository extends JpaRepository<Usuarios, Integer>, CustomRepository<Usuarios> {

    Optional<Usuarios> findByAuthToken(String authToken);

    Optional<Usuarios> findByUserName(String userName);
}
