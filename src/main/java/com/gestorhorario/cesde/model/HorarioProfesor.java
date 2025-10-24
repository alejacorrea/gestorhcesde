package com.gestorhorario.cesde.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "horario_profesor")
@Data
@NoArgsConstructor
public class HorarioProfesor {
    @Id
    @Column(name = "id_horariop")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idHorarioP;

    @Column(name = "materia_profesor", length = 15, nullable = false)
    private String materiaProfesor;

    @Column(name = "fecha_inicio", nullable = false)
    @NotNull
    private LocalDate fechaInicio;

    @Column(name = "hora_inicio", nullable = false)
    @NotNull
    private LocalTime horaInicio;

    @Column(name = "hora_fin", nullable = false)
    @NotNull
    private LocalTime horaFin;

    @Column(name = "instituto", length = 15, nullable = false)
    private String instituto;

    @Pattern(regexp = "Lunes|Martes|Miercoles|Jueves|Viernes|Sabado", 
             message = "La recurrencia debe ser: Lunes, Martes, Miercoles, Jueves, Viernes o Sabado")
    @Column(name = "recurrencia_profesor", length = 15, nullable = false)
    private String recurrenciaDiaProfesor;

    @Column(name = "fecha_finalizacion", nullable = false)
    @NotNull
    private LocalDate fechaFinalizacion;

    @ManyToOne
    @JoinColumn(name = "identificacion_persona", referencedColumnName = "identificacion_persona", nullable = false)
    private Persona persona;

    public HorarioProfesor(String materiaProfesor, LocalDate fechaInicio, LocalTime horaInicio,
                          LocalTime horaFin, String instituto, String recurrenciaDiaProfesor,
                          LocalDate fechaFinalizacion, Persona persona) {
        this.materiaProfesor = materiaProfesor;
        this.fechaInicio = fechaInicio;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.instituto = instituto;
        this.recurrenciaDiaProfesor = recurrenciaDiaProfesor;
        this.fechaFinalizacion = fechaFinalizacion;
        this.persona = persona;
    }
}