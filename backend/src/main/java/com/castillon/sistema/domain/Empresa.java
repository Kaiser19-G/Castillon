package com.castillon.sistema.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/** Entidad JPA mapeada a la tabla EMPRESA (base de datos CASTILLONV2). */
@Entity
@Table(name = "EMPRESA")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Empresa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDEMPRESA", nullable = false)
    private Integer idEmpresa;

    @Column(name = "RUC", columnDefinition = "char(11)")
    @Size(max = 11, message = "RUC no puede exceder 11 caracteres")
    private String ruc;

    @Column(name = "RAZON_SOCIAL", columnDefinition = "nvarchar(90)")
    @Size(max = 90, message = "RAZON_SOCIAL no puede exceder 90 caracteres")
    private String razonSocial;

    @Column(name = "DIRECCION", columnDefinition = "nvarchar(90)")
    @Size(max = 90, message = "DIRECCION no puede exceder 90 caracteres")
    private String direccion;

    @Column(name = "TELEFONO", columnDefinition = "char(10)")
    @Size(max = 10, message = "TELEFONO no puede exceder 10 caracteres")
    private String telefono;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;

    @Transient // La tabla original no tiene columna FOTO_URL: no se lee ni se guarda en BD
    private String fotoUrl;
}
