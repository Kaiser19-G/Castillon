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

/** Entidad JPA mapeada a la tabla DETALLE_PEDIDO (base de datos CASTILLONV2). */
@Entity
@Table(name = "DETALLE_PEDIDO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DetallePedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDDETALLE_PEDIDO", nullable = false)
    private Integer idDetallePedido;

    @Column(name = "IDPEDIDO")
    private Integer idPedido;

    @Column(name = "IDPRODUCTO")
    private Integer idProducto;

    @Column(name = "IDAREA")
    private Integer idArea;

    @Column(name = "IDUSUARIO")
    private Integer idUsuario;

    @Column(name = "CANTIDAD")
    private Integer cantidad;

    @Column(name = "PRECIO", precision = 6, scale = 2)
    @Digits(integer = 4, fraction = 2, message = "PRECIO tiene un formato inválido")
    private BigDecimal precio;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;
}
