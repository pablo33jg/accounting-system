package com.pablo.repository;

import com.pablo.model.Consecutivos;
import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;

@Repository
public interface ConsecutivosRepository extends JpaRepository<Consecutivos, Integer> {
}
