package com.emsi.auth_service.dto;

import com.emsi.auth_service.enums.Role;
import lombok.Data;

@Data
public class UtilisateurRegisterRequest {
    private String username;
    private String password;
    private Role role;            // ADMIN ou EMPLOYE
    private Long employeId;
}
