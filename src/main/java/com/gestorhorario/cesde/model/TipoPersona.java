package com.gestorhorario.cesde.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;

@Entity
@Table(name = "tipo_persona")
@Check(constraints = "rol_persona IN ('Administrador', 'Profesor')")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoPersona {

    @Id
    @Column(name = "id_rol")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rol_persona", nullable = false, length = 40)
    private String rolPersona;

    public TipoPersona(String rolPersona) {
        this.rolPersona = rolPersona;
    }
}