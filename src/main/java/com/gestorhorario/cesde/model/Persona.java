package com.gestorhorario.cesde.model;

import jakarta.persistence.*;


import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "persona") 
@Data
@NoArgsConstructor


public class Persona {
    @Id
    @Column(name = "identificacion_persona", length = 15) 
    private String identificacionPersona;

    @Column(name = "nombre_persona", length = 40, nullable = false)
    private String nombrePersona;

    @Column(name = "correo_persona", length = 100, nullable = false, unique = true)
    private String correoPersona;

    @Column(name = "contrasena_persona", length = 100, nullable = false)
    private String contrasenaPersona;

    @ManyToOne
    @JoinColumn(name = "id_rol", referencedColumnName = "id_rol", nullable = false)
    private TipoPersona tipoPersona;

    public Persona(String identificacionPersona, String nombrePersona, String correoPersona, String contrasenaPersona, TipoPersona tipoPersona) {
        this.identificacionPersona = identificacionPersona;
        this.nombrePersona = nombrePersona;
        this.correoPersona = correoPersona;
        this.contrasenaPersona = contrasenaPersona;
        this.tipoPersona = tipoPersona;
    }

    
}
