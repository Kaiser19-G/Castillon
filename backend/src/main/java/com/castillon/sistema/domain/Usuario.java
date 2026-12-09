package com.castillon.sistema.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/** Entidad JPA mapeada a la tabla USUARIO (base de datos CASTILLONV2). */
@Entity
@Table(name = "USUARIO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDUSUARIO", nullable = false)
    private Integer idUsuario;

    @Column(name = "IDEMPLEADO")
    private Integer idEmpleado;

    @Column(name = "IDTIPO_USUARIO")
    private Integer idTipoUsuario;

    @Column(name = "LOGEO", length = 90)
    @Size(max = 90, message = "LOGEO no puede exceder 90 caracteres")
    private String logeo;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ToString.Exclude
    @Column(name = "CLAVE", length = 255)
    @Size(max = 255, message = "CLAVE no puede exceder 255 caracteres")
    private String clave;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;

    @Column(name = "FOTO_URL", columnDefinition = "nvarchar(255)")
    @Size(max = 255, message = "FOTO_URL no puede exceder 255 caracteres")
    private String fotoUrl;
}
