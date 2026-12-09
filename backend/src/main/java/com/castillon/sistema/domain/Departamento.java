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

/** Entidad JPA mapeada a la tabla DEPARTAMENTO (base de datos CASTILLONV2). */
@Entity
@Table(name = "DEPARTAMENTO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Departamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDDepartamento", nullable = false)
    private Integer idDepartamento;

    @Column(name = "NOMDEPARTAMENTO", length = 70)
    @Size(max = 70, message = "NOMDEPARTAMENTO no puede exceder 70 caracteres")
    private String nomdepartamento;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;
}
