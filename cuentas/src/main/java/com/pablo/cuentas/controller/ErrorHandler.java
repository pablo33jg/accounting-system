package com.pablo.cuentas.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pablo.cuentas.exception.*;
import com.pablo.cuentas.model.ErrorBean;
import feign.codec.ErrorDecoder;
import io.jsonwebtoken.MalformedJwtException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ErrorHandler {

    @ExceptionHandler(InvalidRequestException.class)
    public ResponseEntity<ErrorBean> invalidRequestException(InvalidRequestException e){
        String errores = e.getErrores().stream().reduce(", ",String::concat);
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                ErrorBean.builder().code("402").message(errores).build()
        );
    }

    @ExceptionHandler(MalformedJwtException.class)
    public ResponseEntity<ErrorBean> isMalformedJwtException(MalformedJwtException e){
        e.printStackTrace();
        return ResponseEntity.badRequest().body(
                ErrorBean.builder().code("400").message(e.getMessage()).build()
        );
    }

    @ExceptionHandler(DuplicatedEntityException.class)
    public ResponseEntity<ErrorBean> isDuplicatedEntityException(DuplicatedEntityException e){
        e.printStackTrace();
        return ResponseEntity.badRequest().body(
                ErrorBean.builder().code("402").message(e.getMessage()).build()
        );
    }

    @ExceptionHandler(HasSubLevelsException.class)
    public ResponseEntity<ErrorBean> hasSubLevelException(HasSubLevelsException e){
        e.printStackTrace();
        return ResponseEntity.<ErrorBean>badRequest().body(
                ErrorBean.builder().code("410").message(e.getMessage()).build()
        );
    }

    @ExceptionHandler(DescriptionEntityNotFoundException.class)
    public ResponseEntity<ErrorBean> notFound(DescriptionEntityNotFoundException e){
        e.printStackTrace();
        return ResponseEntity.<ErrorBean>badRequest().body(
                ErrorBean.builder()
                        .code("404")
                        .message(e.getMessage())
                .build()
        );
    }

    @ExceptionHandler(BadFormatException.class)
    public ResponseEntity badFormat(BadFormatException e){
        e.printStackTrace();
        return ResponseEntity.<ErrorBean>badRequest().body(
                ErrorBean.builder()
                .code("409")
                .message(e.getMessage())
                .build()
        );
    }

    @ExceptionHandler(CuentaPadreDetalleException.class)
    public ResponseEntity badFormat(CuentaPadreDetalleException e){
        e.printStackTrace();
        return ResponseEntity.<ErrorBean>badRequest().body(
                ErrorBean.builder()
                        .code("410")
                        .message(e.getMessage())
                        .build()
        );
    }
}
