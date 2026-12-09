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

/** Entidad JPA mapeada a la tabla METODO_PAGO (base de datos CASTILLONV2). */
@Entity
@Table(name = "METODO_PAGO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MetodoPago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDMETODO_PAGO", nullable = false)
    private Integer idMetodoPago;

    @Column(name = "NOMMETODO", length = 90)
    @Size(max = 90, message = "NOMMETODO no puede exceder 90 caracteres")
    private String nommetodo;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;
}
