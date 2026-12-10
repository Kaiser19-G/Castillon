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

/** Entidad JPA mapeada a la tabla MESAS (base de datos CASTILLONV2). */
@Entity
@Table(name = "MESAS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Mesas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDMESA", nullable = false)
    private Integer idMesa;

    @Column(name = "NUMPISO", columnDefinition = "char(2)")
    @Size(max = 2, message = "NUMPISO no puede exceder 2 caracteres")
    private String numpiso;

    @Column(name = "NUNMESA", columnDefinition = "char(2)")
    @Size(max = 2, message = "NUNMESA no puede exceder 2 caracteres")
    private String nunmesa;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;

    /** Solo lectura: "Piso X - Mesa Y" (no existe en la tabla). */
    @Formula("(CONCAT('Piso ', LTRIM(RTRIM(NUMPISO)), ' - Mesa ', LTRIM(RTRIM(NUNMESA))))")
    private String descripcion;
}
