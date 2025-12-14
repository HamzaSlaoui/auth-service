package com.emsi.auth_service.controller;

import com.emsi.auth_service.dto.AuthResponse;
import com.emsi.auth_service.dto.LoginRequest;
import com.emsi.auth_service.dto.UtilisateurRegisterRequest;
import com.emsi.auth_service.entity.Utilisateur;
import com.emsi.auth_service.service.UtilisateurService;
import jakarta.annotation.security.PermitAll;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {

    private final UtilisateurService utilisateurService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UtilisateurRegisterRequest request) {
        return ResponseEntity.ok(utilisateurService.register(request));
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return utilisateurService.login(request);
    }


}
