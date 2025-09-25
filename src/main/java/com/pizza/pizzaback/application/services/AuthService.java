package com.pizza.pizzaback.application.services;

import com.pizza.pizzaback.infrastructure.security.JwtUtil;
import com.pizza.pizzaback.infrastructure.persistence.entity.AdminEntity;
import com.pizza.pizzaback.infrastructure.persistence.repository.AdminRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final JwtUtil jwtUtil;
    private final AdminRepository adminRepository;

    public AuthService(JwtUtil jwtUtil, AdminRepository adminRepository) {
        this.jwtUtil = jwtUtil;
        this.adminRepository = adminRepository;
    }

    public String login(String usuario, String password) {
        // Validación de entrada
        if (usuario == null || password == null || usuario.isBlank() || password.isBlank()) {
            throw new RuntimeException("Credenciales inválidas");
        }
        // Buscar en BD y validar password (texto plano por simplicidad de demo)
        AdminEntity admin = adminRepository.findByUsuario(usuario)
                .orElseThrow(() -> new RuntimeException("Usuario o contraseña incorrectos"));
        if (!password.equals(admin.getPassword())) {
            throw new RuntimeException("Usuario o contraseña incorrectos");
        }
        return jwtUtil.generateToken(usuario);
    }
}
