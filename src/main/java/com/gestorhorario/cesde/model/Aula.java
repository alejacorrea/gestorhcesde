package com.gestorhorario.cesde.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "aula")
@Data
@NoArgsConstructor
public class Aula {
    @Id
    @Column(name = "id_aula")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAula;

    @Column(name = "numero_aula", length = 20, nullable = false)
    private String numeroAula;

    @Min(value = 1, message = "La capacidad del aula debe ser mayor a 0")
    @Column(name = "capacidad_aula", nullable = false)
    private Long capacidadAula;  

    @ManyToOne
    @JoinColumn(name = "id_sede", referencedColumnName = "id_sede", nullable = false)
    private Sede sede;

    public Aula(String numeroAula, Long capacidadAula, Sede sede) {
        this.numeroAula = numeroAula;
        this.capacidadAula = capacidadAula;
        this.sede = sede;
    }
}