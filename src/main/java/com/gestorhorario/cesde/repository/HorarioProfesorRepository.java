package com.gestorhorario.cesde.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gestorhorario.cesde.model.HorarioProfesor;

@Repository
public interface HorarioProfesorRepository extends JpaRepository<HorarioProfesor, Long> {
    
}
