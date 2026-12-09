package com.castillon.sistema.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/** Entidad JPA mapeada a la tabla TIPO_USUARIO (base de datos CASTILLONV2). */
@Entity
@Table(name = "TIPO_USUARIO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class TipoUsuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDTIPO_USUARIO", nullable = false)
    private Integer idTipoUsuario;

    @Column(name = "NOMUSUARIO", length = 90)
    @Size(max = 90, message = "NOMUSUARIO no puede exceder 90 caracteres")
    private String nomusuario;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;
}
