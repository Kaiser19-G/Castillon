package com.castillon.sistema.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/** Entidad JPA mapeada a la tabla INGRESO (base de datos CASTILLONV2). */
@Entity
@Table(name = "INGRESO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Ingreso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDINGRESO", nullable = false)
    private Integer idIngreso;

    @Column(name = "IDDEUDA_GENERADA")
    private Integer idDeudaGenerada;

    @Column(name = "IDBANCO")
    private Integer idBanco;

    @Column(name = "FECHAPAGO")
    private LocalDate fechapago;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;
}
