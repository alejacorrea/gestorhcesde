package com.gestorhorario.cesde.model;



import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "materia") 
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Materia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_materia")
    private Long idMateria;

    @Column(name = "nombre_materia", length = 50, nullable = false, unique = true)
    private String nombreMateria;

    public Materia(String nombreMateria) {
        this.nombreMateria = nombreMateria;
    }
}
