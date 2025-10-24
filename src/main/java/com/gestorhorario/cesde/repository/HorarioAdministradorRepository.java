package com.gestorhorario.cesde.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.gestorhorario.cesde.model.HorarioAdministrador;

@Repository
public interface HorarioAdministradorRepository extends JpaRepository<HorarioAdministrador, Long> {
    
}
