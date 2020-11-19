package com.pablo.polizas.controller;

import com.pablo.polizas.exception.IdEntityNotFoundException;
import com.pablo.polizas.model.ErrorBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class HandlerException {

    @ExceptionHandler(IdEntityNotFoundException.class)
    public ResponseEntity entityNotFoundException(IdEntityNotFoundException e){
        return ResponseEntity.badRequest().body(ErrorBean.builder().code("404").message(e.getMessage()).build());
    }
}
