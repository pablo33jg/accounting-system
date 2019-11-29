package com.pablo.empresas.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pablo.empresas.exception.*;
import io.jsonwebtoken.MalformedJwtException;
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

    @ExceptionHandler(UnauthorizedException.class)
    public HttpEntity unauthorized(UnauthorizedException e){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
    }

    @ExceptionHandler(MalformedJwtException.class)
    public HttpEntity isMalformedJwtException(MalformedJwtException e){
        return ResponseEntity.status(HttpStatus.PRECONDITION_FAILED).body(null);
    }

    @ExceptionHandler(DuplicatedEntityException.class)
    public HttpEntity isDuplicatedEntityException(DuplicatedEntityException e){
        HashMap<String, Object> body = new HashMap<>();
        body.put("message", e.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }

    @ExceptionHandler(IdEntityNotFoundException.class)
    public HttpEntity entityWithIdNotFound(IdEntityNotFoundException exception){
        HashMap<String, Object> body = new HashMap<>();
        body.put("message", exception.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(InvalidRfcException.class)
    public HttpEntity invalidRfc(InvalidRfcException exception){
        HashMap<String, Object> body = new HashMap<>();
        body.put("message", exception.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }
}
