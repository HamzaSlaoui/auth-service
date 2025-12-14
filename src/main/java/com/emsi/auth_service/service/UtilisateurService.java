package com.emsi.auth_service.service;

import com.emsi.auth_service.dto.AuthResponse;
import com.emsi.auth_service.dto.LoginRequest;
import com.emsi.auth_service.dto.UtilisateurRegisterRequest;
import com.emsi.auth_service.entity.Utilisateur;
import com.emsi.auth_service.exception.DuplicateResourceException;
import com.emsi.auth_service.repository.UtilisateurRepository;
import com.emsi.auth_service.security.JwtService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@AllArgsConstructor
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public Utilisateur register(UtilisateurRegisterRequest request) {

        if (utilisateurRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateResourceException("username", "Cet email/username existe déjà");
        }

        Utilisateur user = Utilisateur.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .employeId(request.getEmployeId())
                .build();

        return utilisateurRepository.save(user);
    }

    public AuthResponse login(LoginRequest request) {

        Utilisateur utilisateur = utilisateurRepository
                .findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        if (!passwordEncoder.matches(request.getPassword(), utilisateur.getPassword())) {
            throw new RuntimeException("Mot de passe incorrect");
        }

        String token = jwtService.generateToken(
                utilisateur.getUsername(),
                utilisateur.getEmployeId(),
                utilisateur.getRole().name()
        );

        return new AuthResponse(token, utilisateur.getRole().name(), utilisateur.getEmployeId(), utilisateur.getId());
    }
}