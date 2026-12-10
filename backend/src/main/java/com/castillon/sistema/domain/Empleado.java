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
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/** Entidad JPA mapeada a la tabla EMPLEADO (base de datos CASTILLONV2). */
@Entity
@Table(name = "EMPLEADO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDEMPLEADO", nullable = false)
    private Integer idEmpleado;

    @Column(name = "IDPERSONA")
    private Integer idPersona;

    @Column(name = "IDCONTRATO")
    private Integer idContrato;

    @Column(name = "IDCARGO")
    private Integer idCargo;

    @Column(name = "SALARIO", precision = 6, scale = 2)
    @Digits(integer = 4, fraction = 2, message = "SALARIO tiene un formato inválido")
    private BigDecimal salario;

    @Column(name = "TURNO", length = 90)
    @Size(max = 90, message = "TURNO no puede exceder 90 caracteres")
    private String turno;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;

    /** Solo lectura: nombre completo de la persona del empleado (no existe en la tabla). */
    @Formula("((SELECT LTRIM(RTRIM(CONCAT(p.NOMBRES, ' ', p.APEPATERNO, ' ', p.APEMATERNO))) FROM PERSONA p WHERE p.IDPERSONA = IDPERSONA))")
    private String nombreEmpleado;
}
