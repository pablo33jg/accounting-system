package com.pablo.polizas.controller;

import com.pablo.polizas.exception.IdEntityNotFoundException;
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
        Map<String, Object> body = new HashMap<>();
        body.put("message", e.getMessage());
        body.put("id", e.getId());
        body.put("description", e.getDesciption());
        body.put("catalog", e.getClase());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }
}
