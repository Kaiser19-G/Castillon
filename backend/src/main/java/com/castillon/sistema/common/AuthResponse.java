package com.castillon.sistema.common;

public record AuthResponse(String token, String tokenType, MeResponse usuario) {
    public AuthResponse(String token, MeResponse usuario) {
        this(token, "Bearer", usuario);
    }
}
