package com.gestorhorario.cesde.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gestorhorario.cesde.model.Aula;

@Repository
public interface AulaRepository  extends JpaRepository<Aula, Long> {
    
}
