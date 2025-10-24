package com.gestorhorario.cesde.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.gestorhorario.cesde.model.TipoPersona;

@Repository
public interface TipoPersonaRepository extends JpaRepository<TipoPersona, Long>  {
    
}
