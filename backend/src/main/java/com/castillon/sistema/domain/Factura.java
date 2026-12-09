package com.castillon.sistema.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/** Entidad JPA mapeada a la tabla FACTURA (base de datos CASTILLONV2). */
@Entity
@Table(name = "FACTURA")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Factura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDFACTURA", nullable = false)
    private Integer idFactura;

    @Column(name = "IDVENTAS")
    private Integer idVentas;

    @Column(name = "FECHAEMISION", columnDefinition = "datetime")
    private LocalDateTime fechaemision;

    @Column(name = "NUMERO", columnDefinition = "char(4)")
    @Size(max = 4, message = "NUMERO no puede exceder 4 caracteres")
    private String numero;

    @Column(name = "SERIE", columnDefinition = "char(6)")
    @Size(max = 6, message = "SERIE no puede exceder 6 caracteres")
    private String serie;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;
}
