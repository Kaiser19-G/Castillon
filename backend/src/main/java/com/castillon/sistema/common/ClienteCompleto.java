package com.castillon.sistema.common;

import com.castillon.sistema.domain.Empresa;
import com.castillon.sistema.domain.Persona;
import jakarta.validation.Valid;

/**
 * Cliente con sus datos reales. En CASTILLONV2 la tabla CLIENTE solo enlaza
 * a PERSONA o EMPRESA, asi que para registrar un cliente nuevo se inserta la
 * PERSONA o la EMPRESA y el trigger de la BD (TR_PERSONA_CLIENTE /
 * TR_EMPRESA_CLIENTE) crea la fila de CLIENTE.
 *
 * @param idCliente solo en respuestas
 * @param tipo      PERSONA o EMPRESA
 * @param persona   datos si tipo = PERSONA
 * @param empresa   datos si tipo = EMPRESA
 * @param estado    estado del cliente ('1' activo, '0' inactivo)
 */
public record ClienteCompleto(
        Integer idCliente,
        String tipo,
        @Valid Persona persona,
        @Valid Empresa empresa,
        String estado) {
}
