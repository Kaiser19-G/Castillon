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

/** Entidad JPA mapeada a la tabla CONTRATO (base de datos CASTILLONV2). */
@Entity
@Table(name = "CONTRATO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Contrato {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDCONTRATO", nullable = false)
    private Integer idContrato;

    @Column(name = "NOMCONTRATO", columnDefinition = "nvarchar(90)")
    @Size(max = 90, message = "NOMCONTRATO no puede exceder 90 caracteres")
    private String nomcontrato;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;
}
