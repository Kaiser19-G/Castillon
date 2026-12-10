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
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/** Entidad JPA mapeada a la tabla PEDIDOS (base de datos CASTILLONV2). */
@Entity
@Table(name = "PEDIDOS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Pedidos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDPEDIDO", nullable = false)
    private Integer idPedido;

    @Column(name = "IDMESA")
    private Integer idMesa;

    @Column(name = "FECHA")
    private LocalDate fecha;

    @Column(name = "ESTADO", columnDefinition = "char(1)")
    @Size(max = 1, message = "ESTADO no puede exceder 1 caracteres")
    private String estado;

    /** Solo lectura: "Pedido #15 - Piso 1 - Mesa 3 - 09/12/2026" (no existe en la tabla). */
    @Formula("(CONCAT('Pedido #', IDPEDIDO, "
            + "' - ', (SELECT CONCAT('Piso ', LTRIM(RTRIM(m.NUMPISO)), ' - Mesa ', LTRIM(RTRIM(m.NUNMESA))) FROM MESAS m WHERE m.IDMESA = IDMESA), "
            + "' - ', FORMAT(FECHA, 'dd/MM/yyyy')))")
    private String descripcion;
}
