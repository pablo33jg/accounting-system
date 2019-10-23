package com.pablo.login.repository;

import com.pablo.login.model.Nonce;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface NonceRepository extends JpaRepository<Nonce, Integer> {

    @Query("SELECT nonce FROM Nonce nonce WHERE usuarioId.id = :usuarioId")
    List<Nonce> findByUsuarioId(Integer usuarioId);
}
