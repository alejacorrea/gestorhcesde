package com.gestorhorario.cesde.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "horario_admin")
@Data
@NoArgsConstructor
public class HorarioAdministrador {
    @Id
    @Column(name = "id_horario")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idHorario;

    @Column(name = "fecha_inicio", nullable = false)
    @NotNull
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin", nullable = false)
    @NotNull
    private LocalDate fechaFin;

    @Column(name = "hora_inicio", nullable = false)
    @NotNull
    private LocalTime horaInicio;

    @Column(name = "hora_fin", nullable = false)
    @NotNull
    private LocalTime horaFin;

    @Column(name = "inicio_periodo", nullable = false)
    @NotNull
    private LocalDate inicioPeriodo;

    @Column(name = "fin_periodo", nullable = false)
    @NotNull
    private LocalDate finPeriodo;

    @Pattern(regexp = "Lunes|Martes|Miercoles|Jueves|Viernes|Sabado", message = "La recurrencia debe ser: Lunes, Martes, Miercoles, Jueves, Viernes o Sabado")
    @Column(name = "recurrencia_admin", length = 15, nullable = false)
    private String recurrenciaAdmin;

    @ManyToOne
    @JoinColumn(name = "id_materia", referencedColumnName = "id_materia", nullable = false)
    private Materia materia;

    @ManyToOne
    @JoinColumn(name = "id_sede", referencedColumnName = "id_sede", nullable = false)
    private Sede sede;

    @ManyToOne
    @JoinColumn(name = "id_aula", referencedColumnName = "id_aula", nullable = false)
    private Aula aula;

    @ManyToOne
    @JoinColumn(name = "identificacion_persona", referencedColumnName = "identificacion_persona", nullable = false)
    private Persona persona;

    public HorarioAdministrador(LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio,
            LocalTime horaFin, LocalDate inicioPeriodo, LocalDate finPeriodo,
            String recurrenciaAdmin, Materia materia, Sede sede,
            Aula aula, Persona persona) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.inicioPeriodo = inicioPeriodo;
        this.finPeriodo = finPeriodo;
        this.recurrenciaAdmin = recurrenciaAdmin;
        this.materia = materia;
        this.sede = sede;
        this.aula = aula;
        this.persona = persona;
    }
}