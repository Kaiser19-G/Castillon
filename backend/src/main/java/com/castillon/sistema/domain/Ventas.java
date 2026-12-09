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
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/** Entidad JPA mapeada a la tabla VENTAS (base de datos CASTILLONV2). */
@Entity
@Table(name = "VENTAS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Ventas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDVENTAS", nullable = false)
    private Integer idVentas;

    @Column(name = "IDCLIENTE")
    private Integer idCliente;

    @Column(name = "IDMETODO_PAGO")
    private Integer idMetodoPago;

    @Column(name = "IDPEDIDO")
    private Integer idPedido;

    @Column(name = "IDUSUARIO")
    private Integer idUsuario;

    @Column(name = "FECHAVENTA")
    private LocalDate fechaventa;

    @Column(name = "DOCUMENTO", columnDefinition = "char(1)")
    @Size(max = 1, message = "DOCUMENTO no puede exceder 1 caracteres")
    private String documento;

    @Column(name = "MONTOTOTAL", precision = 6, scale = 2)
    @Digits(integer = 4, fraction = 2, message = "MONTOTOTAL tiene un formato inválido")
    private BigDecimal montototal;

    @Column(name = "DESCUENTO", precision = 6, scale = 2)
    @Digits(integer = 4, fraction = 2, message = "DESCUENTO tiene un formato inválido")
    private BigDecimal descuento;

    @Column(name = "SUBTOTOTAL", precision = 6, scale = 2)
    @Digits(integer = 4, fraction = 2, message = "SUBTOTOTAL tiene un formato inválido")
    private BigDecimal subtototal;

    @Column(name = "IGV", precision = 6, scale = 2)
    @Digits(integer = 4, fraction = 2, message = "IGV tiene un formato inválido")
    private BigDecimal igv;

    @Column(name = "TOTALPAGAR", precision = 10, scale = 2)
    @Digits(integer = 8, fraction = 2, message = "TOTALPAGAR tiene un formato inválido")
    private BigDecimal totalpagar;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;
}
