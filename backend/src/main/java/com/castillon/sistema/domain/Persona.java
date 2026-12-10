package com.castillon.sistema.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Formula;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/** Entidad JPA mapeada a la tabla PERSONA (base de datos CASTILLONV2). */
@Entity
@Table(name = "PERSONA")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDPERSONA", nullable = false)
    private Integer idPersona;

    @Column(name = "IDDISTRITO")
    private Integer idDistrito;

    @Column(name = "NOMBRES", length = 80)
    @Size(max = 80, message = "NOMBRES no puede exceder 80 caracteres")
    private String nombres;

    @Column(name = "APEPATERNO", length = 70)
    @Size(max = 70, message = "APEPATERNO no puede exceder 70 caracteres")
    private String apepaterno;

    @Column(name = "APEMATERNO", length = 70)
    @Size(max = 70, message = "APEMATERNO no puede exceder 70 caracteres")
    private String apematerno;

    @Column(name = "EST_CIVIL", columnDefinition = "char(2)")
    @Size(max = 2, message = "EST_CIVIL no puede exceder 2 caracteres")
    private String estCivil;

    @Column(name = "DNI", columnDefinition = "char(8)")
    @Size(max = 8, message = "DNI no puede exceder 8 caracteres")
    private String dni;

    @Column(name = "DIRECCION", columnDefinition = "nvarchar(90)")
    @Size(max = 90, message = "DIRECCION no puede exceder 90 caracteres")
    private String direccion;

    @Column(name = "CELULAR", columnDefinition = "char(9)")
    @Size(max = 9, message = "CELULAR no puede exceder 9 caracteres")
    private String celular;

    @Column(name = "FECNAC")
    private LocalDate fecnac;

    @Column(name = "CORREO", length = 80)
    @Size(max = 80, message = "CORREO no puede exceder 80 caracteres")
    private String correo;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;

    @Transient // La tabla original no tiene columna FOTO_URL: no se lee ni se guarda en BD
    private String fotoUrl;

    /** Solo lectura: nombres + apellidos (no existe en la tabla). */
    @Formula("(LTRIM(RTRIM(CONCAT(NOMBRES, ' ', APEPATERNO, ' ', APEMATERNO))))")
    private String nombreCompleto;
}
