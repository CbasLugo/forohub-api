package com.forohub.forohub.controller;

import com.forohub.forohub.dto.auth.LoginRequest;
import com.forohub.forohub.dto.auth.LoginResponse;
import com.forohub.forohub.exception.BusinessException;
import com.forohub.forohub.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody @Valid LoginRequest request) {

        // Usuario hardcodeado para el challenge
        if (!request.username().equals("admin") || !request.password().equals("1234")) {
            throw new BusinessException("Credenciales inválidas");
        }

        String token = jwtService.generateToken(request.username());

        return new LoginResponse(token);
    }
}