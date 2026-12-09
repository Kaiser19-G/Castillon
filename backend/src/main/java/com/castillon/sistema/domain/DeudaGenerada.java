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

/** Entidad JPA mapeada a la tabla DEUDA_GENERADA (base de datos CASTILLONV2). */
@Entity
@Table(name = "DEUDA_GENERADA")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DeudaGenerada {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDDEUDA_GENERADA", nullable = false)
    private Integer idDeudaGenerada;

    @Column(name = "IDVENTAS")
    private Integer idVentas;

    @Column(name = "DESCRIPCION", length = 90)
    @Size(max = 90, message = "DESCRIPCION no puede exceder 90 caracteres")
    private String descripcion;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;
}
