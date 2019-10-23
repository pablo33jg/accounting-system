package com.pablo.login.service;

import com.pablo.login.exception.IdEntityNotFoundException;
import com.pablo.login.model.Nonce;
import com.pablo.login.repository.NonceRepository;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class NonceService {

    private final NonceRepository nonceRepository;

    public NonceService(NonceRepository nonceRepository){
        this.nonceRepository = nonceRepository;
    }

    public void save(Nonce nonce){
        nonceRepository.save(nonce);
    }

    public Nonce findById(Integer id){
        return nonceRepository.findById(id)
                .orElseThrow(() -> IdEntityNotFoundException.from(id, Nonce.class.getSimpleName()));
    }

    public void delete(Integer usuarioId){
        List<Nonce> nonces = nonceRepository.findByUsuarioId(usuarioId);
        nonces.forEach(n -> nonceRepository.delete(n));
    }

    public List<Nonce> findByUsuarioId(Integer usuarioId){
        return nonceRepository.findByUsuarioId(usuarioId);
    }
}
