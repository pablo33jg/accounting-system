package com.pablo.login.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pablo.login.exception.DescriptionEntityNotFoundException;
import com.pablo.login.exception.IdEntityNotFoundException;
import com.pablo.login.exception.InvalidRequestException;
import com.pablo.login.model.ErrorBean;
import io.jsonwebtoken.ExpiredJwtException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;

@RestControllerAdvice
public class ErrorHandler {

    @Autowired
    ObjectMapper objectMapper;

    @ExceptionHandler(InvalidRequestException.class)
    public ResponseEntity<ErrorBean> invalidRequestException(InvalidRequestException e){
        ErrorBean error = ErrorBean.builder().code("400").message(e.getMessage()).build();
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
    }

    @ExceptionHandler(IdEntityNotFoundException.class)
    public ResponseEntity<ErrorBean> idNotFound(IdEntityNotFoundException e){
        ErrorBean errorBean = ErrorBean.builder().code("404").message("Bad credentials").build();
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorBean);
    }

    @ExceptionHandler(DescriptionEntityNotFoundException.class)
    public ResponseEntity<ErrorBean> descriptionNotFound(DescriptionEntityNotFoundException e){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ErrorBean.builder().code("409").message("Bad credentials").build());
    }

    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<ErrorBean> expirationToken(ExpiredJwtException e){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ErrorBean.builder().code("408").message(e.getMessage()).build());
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorBean> authenticationExceptio(AuthenticationException e){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ErrorBean.builder().code("409").message("Bad credentials").build());
    }
}
