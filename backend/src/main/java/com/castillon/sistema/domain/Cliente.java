package com.castillon.sistema.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Formula;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/** Entidad JPA mapeada a la tabla CLIENTE (base de datos CASTILLONV2). */
@Entity
@Table(name = "CLIENTE")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDCLIENTE", nullable = false)
    private Integer idCliente;

    @Column(name = "IDPERSONA")
    private Integer idPersona;

    @Column(name = "IDEMPRESA")
    private Integer idEmpresa;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;

    /* ---- Campos de solo lectura (no existen en la tabla, se calculan con un SELECT) ---- */

    /** Nombre visible del cliente: nombre completo de la persona o razón social de la empresa. */
    @Formula("(COALESCE("
            + "(SELECT NULLIF(LTRIM(RTRIM(CONCAT(p.NOMBRES, ' ', p.APEPATERNO, ' ', p.APEMATERNO))), '') FROM PERSONA p WHERE p.IDPERSONA = IDPERSONA), "
            + "(SELECT LTRIM(RTRIM(e.RAZON_SOCIAL)) FROM EMPRESA e WHERE e.IDEMPRESA = IDEMPRESA)))")
    private String nombreCliente;

    /** DNI de la persona o RUC de la empresa. */
    @Formula("(COALESCE("
            + "(SELECT RTRIM(p.DNI) FROM PERSONA p WHERE p.IDPERSONA = IDPERSONA), "
            + "(SELECT RTRIM(e.RUC) FROM EMPRESA e WHERE e.IDEMPRESA = IDEMPRESA)))")
    private String documentoCliente;

    /** PERSONA o EMPRESA. */
    @Formula("(CASE WHEN IDPERSONA IS NOT NULL THEN 'PERSONA' WHEN IDEMPRESA IS NOT NULL THEN 'EMPRESA' ELSE 'SIN DATOS' END)")
    private String tipoCliente;
}
