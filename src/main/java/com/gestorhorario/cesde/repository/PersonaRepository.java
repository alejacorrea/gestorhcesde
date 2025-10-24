package com.gestorhorario.cesde.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.gestorhorario.cesde.model.Persona;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, String> {
    
}
