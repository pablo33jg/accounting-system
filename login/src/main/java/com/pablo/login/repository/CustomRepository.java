package com.pablo.login.repository;

import com.pablo.login.util.FiltroWrapper;

import java.util.List;

public interface CustomRepository<T> {

    List<T> findPage(FiltroWrapper filtros) throws NoSuchFieldException, ClassNotFoundException;

    Long countAll(FiltroWrapper filtros) throws ClassNotFoundException, NoSuchFieldException;
}
