package com.gestorhorario.cesde.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gestorhorario.cesde.model.Sede;

@Repository
public interface SedeRepository extends JpaRepository<Sede, Long> {

}
