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

/** Entidad JPA mapeada a la tabla DISTRITO (base de datos CASTILLONV2). */
@Entity
@Table(name = "DISTRITO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Distrito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDDISTRITO", nullable = false)
    private Integer idDistrito;

    @Column(name = "IDPROVINCIA")
    private Integer idProvincia;

    @Column(name = "NOMDISTRITO", length = 70)
    @Size(max = 70, message = "NOMDISTRITO no puede exceder 70 caracteres")
    private String nomdistrito;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;
}
