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

/** Entidad JPA mapeada a la tabla PRODUCTO (base de datos CASTILLONV2). */
@Entity
@Table(name = "PRODUCTO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDPRODUCTO", nullable = false)
    private Integer idProducto;

    @Column(name = "IDCATEGORIA")
    private Integer idCategoria;

    @Column(name = "NOMPRODUCTO", columnDefinition = "nvarchar(100)")
    @Size(max = 100, message = "NOMPRODUCTO no puede exceder 100 caracteres")
    private String nomproducto;

    @Column(name = "DESCRIPCION", columnDefinition = "nvarchar(100)")
    @Size(max = 100, message = "DESCRIPCION no puede exceder 100 caracteres")
    private String descripcion;

    @Column(name = "PRECIO", precision = 6, scale = 2)
    @Digits(integer = 4, fraction = 2, message = "PRECIO tiene un formato inválido")
    private BigDecimal precio;

    @Column(name = "MARCA", columnDefinition = "nvarchar(50)")
    @Size(max = 50, message = "MARCA no puede exceder 50 caracteres")
    private String marca;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;

    @Column(name = "FOTO_URL", columnDefinition = "nvarchar(255)")
    @Size(max = 255, message = "FOTO_URL no puede exceder 255 caracteres")
    private String fotoUrl;
}
