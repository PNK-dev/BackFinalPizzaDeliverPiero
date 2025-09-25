package com.pizza.pizzaback.infrastructure.controllers;

import com.pizza.pizzaback.application.services.AuthService;
import com.pizza.pizzaback.infrastructure.dto.AdminDto;
import com.pizza.pizzaback.infrastructure.persistence.entity.AdminEntity;
import com.pizza.pizzaback.infrastructure.persistence.repository.AdminRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admins")
@CrossOrigin(origins = {"*"})
public class AdminController {

    private final AuthService authService;
    private final AdminRepository adminRepository;

    public AdminController(AuthService authService, AdminRepository adminRepository) {
        this.authService = authService;
        this.adminRepository = adminRepository;
        // Seed default admin for demo login if not exists
        if (!adminRepository.existsByUsuarioIgnoreCase("admin")) {
            AdminEntity seed = new AdminEntity();
            seed.setUsuario("admin");
            seed.setPassword("admin123");
            seed.setNombres("Administrador");
            seed.setRol("Administrador");
            adminRepository.save(seed);
        }
    }

    @GetMapping
    public List<AdminDto> all() {
        return adminRepository.findAll().stream().map(this::toDtoWithoutPassword).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdminDto> get(@PathVariable Long id) {
        return adminRepository.findById(id)
                .map(this::toDtoWithoutPassword)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AdminDto> create(@RequestBody AdminDto dto) {
        if (dto.getUsuario() == null || dto.getUsuario().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        // Basic uniqueness by usuario
        if (adminRepository.existsByUsuarioIgnoreCase(dto.getUsuario())) {
            return ResponseEntity.status(409).build();
        }
        AdminEntity entity = toEntity(dto);
        if (entity.getRol() == null) entity.setRol("Administrador");
        AdminEntity saved = adminRepository.save(entity);
        return ResponseEntity.ok(toDtoWithoutPassword(saved));
    }

    @PostMapping("/login")
    public ResponseEntity<AdminDto> login(@RequestBody AdminDto credentials) {
        try {
            // Validate using AuthService (throws RuntimeException on invalid)
            authService.login(credentials.getUsuario(), credentials.getPassword());
            Optional<AdminEntity> found = adminRepository.findByUsuario(credentials.getUsuario());
            if (found.isPresent()) {
                return ResponseEntity.ok(toDtoWithoutPassword(found.get()));
            }
            return ResponseEntity.status(404).build();
        } catch (RuntimeException ex) {
            return ResponseEntity.status(401).build();
        }
    }

    private AdminDto toDtoWithoutPassword(AdminEntity e) {
        return new AdminDto(e.getId(), e.getUsuario(), null, e.getNombres(), e.getRol());
    }

    private AdminEntity toEntity(AdminDto dto) {
        AdminEntity e = new AdminEntity();
        e.setId(dto.getId());
        e.setUsuario(dto.getUsuario());
        e.setPassword(dto.getPassword());
        e.setNombres(dto.getNombres());
        e.setRol(dto.getRol());
        return e;
    }
}
