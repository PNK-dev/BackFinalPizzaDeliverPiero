package com.pizza.pizzaback.infrastructure.controllers;

import com.pizza.pizzaback.infrastructure.persistence.entity.TipoMasaEntity;
import com.pizza.pizzaback.infrastructure.persistence.repository.TipoMasaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipos-masa")
public class TipoMasaController {
    private final TipoMasaRepository repo;
    public TipoMasaController(TipoMasaRepository repo) { this.repo = repo; }

    @GetMapping
    public List<TipoMasaEntity> all() { return repo.findAll(); }

    @PostMapping
    public TipoMasaEntity create(@RequestBody TipoMasaEntity e) { return repo.save(e); }

    @PutMapping("/{id}")
    public ResponseEntity<TipoMasaEntity> update(@PathVariable Long id, @RequestBody TipoMasaEntity e) {
        return repo.findById(id).map(found -> {
            if (e.getNombre() != null) found.setNombre(e.getNombre());
            if (e.getDescripcion() != null) found.setDescripcion(e.getDescripcion());
            if (e.getPrecioExtra() != null) found.setPrecioExtra(e.getPrecioExtra());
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
