package com.pizza.pizzaback.infrastructure.controllers;

import com.pizza.pizzaback.infrastructure.persistence.entity.ClienteEntity;
import com.pizza.pizzaback.infrastructure.persistence.repository.ClienteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    private final ClienteRepository repo;
    public ClienteController(ClienteRepository repo) { this.repo = repo; }

    @GetMapping
    public List<ClienteEntity> all() { return repo.findAll(); }

    @PostMapping
    public ClienteEntity create(@RequestBody ClienteEntity e) { return repo.save(e); }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteEntity> update(@PathVariable Long id, @RequestBody ClienteEntity e) {
        return repo.findById(id).map(found -> {
            if (e.getNombres() != null) found.setNombres(e.getNombres());
            if (e.getTelefono() != null) found.setTelefono(e.getTelefono());
            if (e.getDireccion() != null) found.setDireccion(e.getDireccion());
            return ResponseEntity.ok(repo.save(found));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
