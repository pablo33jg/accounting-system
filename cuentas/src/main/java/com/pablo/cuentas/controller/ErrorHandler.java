package com.pablo.cuentas.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pablo.cuentas.exception.DuplicatedEntityException;
import com.pablo.cuentas.exception.HasSubLevelsException;
import com.pablo.cuentas.exception.InvalidRequestException;
import com.pablo.cuentas.exception.UnauthorizedException;
import io.jsonwebtoken.MalformedJwtException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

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
        return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
    }

    @ExceptionHandler(HasSubLevelsException.class)
    public HttpEntity hasSubLevelException(HasSubLevelsException e){
        Map<String, Object> body = new HashMap<>();
        body.put("message", e.getMessage());
        return ResponseEntity.status(HttpStatus.FAILED_DEPENDENCY).body(body);
    }
}
