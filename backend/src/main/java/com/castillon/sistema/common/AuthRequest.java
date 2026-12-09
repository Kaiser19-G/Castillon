package com.castillon.sistema.common;

import jakarta.validation.constraints.NotBlank;

public record AuthRequest(@NotBlank String logeo, @NotBlank String clave) {
}
