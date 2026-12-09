package com.castillon.sistema.controller;

import com.castillon.sistema.common.ApiResponse;
import com.castillon.sistema.common.AuthRequest;
import com.castillon.sistema.common.AuthResponse;
import com.castillon.sistema.common.ChangePasswordRequest;
import com.castillon.sistema.common.MeResponse;
import com.castillon.sistema.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(@Valid @RequestBody AuthRequest request) {
        return ApiResponse.ok("Sesión iniciada", authService.login(request));
    }

    @GetMapping("/me")
    public ApiResponse<MeResponse> me(@AuthenticationPrincipal UserDetails userDetails) {
        return ApiResponse.ok(authService.me(userDetails.getUsername()));
    }

    @PostMapping("/cambiar-clave")
    public ApiResponse<Void> changePassword(@AuthenticationPrincipal UserDetails userDetails,
                                            @Valid @RequestBody ChangePasswordRequest request) {
        authService.changePassword(userDetails.getUsername(), request);
        return ApiResponse.ok("Clave actualizada", null);
    }
}
