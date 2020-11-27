package com.pablo.saldos.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pablo.saldos.model.ErrorBean;
import feign.FeignException;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ErrorHandler {

    @ExceptionHandler(FeignException.class)
    public ResponseEntity shouldFeignException(FeignException e){
        String content = e.contentUTF8();
        ErrorBean errorBean = null;
        try {
            errorBean = new ObjectMapper().readValue(content, ErrorBean.class);
        } catch (JsonProcessingException jsonProcessingException) {
            jsonProcessingException.printStackTrace();
            errorBean = ErrorBean.builder().code("500").message("Error en el catalogo de cuentas").build();
        }
        catch (Exception ex) {
            e.printStackTrace();
            errorBean = ErrorBean.builder().code("500").message("no se puede leer contenido de cuentas").build();
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorBean);
    }
}
