package com.pablo.login.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pablo.login.exception.DescriptionEntityNotFoundException;
import com.pablo.login.exception.IdEntityNotFoundException;
import com.pablo.login.exception.InvalidRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;

@RestControllerAdvice
public class ErrorHandler {

    @Autowired
    ObjectMapper objectMapper;

    @ExceptionHandler(InvalidRequestException.class)
    public HttpEntity invalidRequestException(InvalidRequestException e){
        HashMap<String, Object> body = new HashMap<>();
        body.put("message", e.getMessage());
        body.put("errores", e.getErrores());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(IdEntityNotFoundException.class)
    public HttpEntity idNotFound(IdEntityNotFoundException e){
        HashMap<String, Object> body = new HashMap<>();
        body.put("message", e.getMessage());
        body.put("id", e.getId());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(DescriptionEntityNotFoundException.class)
    public HttpEntity descriptionNotFound(DescriptionEntityNotFoundException e){
        HashMap<String, Object> body = new HashMap<>();
        body.put("message", e.getMessage());
        body.put("descripcion", e.getDescription());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }
}
