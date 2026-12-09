package com.castillon.sistema.common;

import java.util.List;

public record MeResponse(
        Integer idUsuario,
        String logeo,
        String tipoUsuario,
        List<String> roles,
        String fotoUrl
) {
}
