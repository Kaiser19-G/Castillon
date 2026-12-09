package com.castillon.sistema.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/** Entidad JPA mapeada a la tabla EGRESO (base de datos CASTILLONV2). */
@Entity
@Table(name = "EGRESO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Egreso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDEGRESO", nullable = false)
    private Integer idEgreso;

    @Column(name = "IDVENTAS")
    private Integer idVentas;

    @Column(name = "NUMRECIBO", columnDefinition = "char(10)")
    @Size(max = 10, message = "NUMRECIBO no puede exceder 10 caracteres")
    private String numrecibo;

    @Column(name = "DETALLE", length = 90)
    @Size(max = 90, message = "DETALLE no puede exceder 90 caracteres")
    private String detalle;

    @Column(name = "TOTAL", precision = 6, scale = 2)
    @Digits(integer = 4, fraction = 2, message = "TOTAL tiene un formato inválido")
    private BigDecimal total;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;
}
