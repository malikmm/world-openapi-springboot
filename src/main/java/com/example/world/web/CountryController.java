package com.example.world.web;

import com.example.world.model.Country;
import com.example.world.repo.CountryRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/countries")
public class CountryController {

    private final CountryRepository repo;

    public CountryController(CountryRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Country> all() {
        return repo.findAll();
    }

    @GetMapping("/{code}")
    public ResponseEntity<Country> one(@PathVariable String code) {
        return repo.findById(code).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Country> create(@Valid @RequestBody Country c) {
        if (repo.existsById(c.getCode())) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(repo.save(c));
    }

    @PutMapping("/{code}")
    public ResponseEntity<Country> update(@PathVariable String code, @Valid @RequestBody Country c) {
        return repo.findById(code)
                .map(existing -> {
                    c.setCode(code);
                    return ResponseEntity.ok(repo.save(c));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<Void> delete(@PathVariable String code) {
        if (!repo.existsById(code)) return ResponseEntity.notFound().build();
        repo.deleteById(code);
        return ResponseEntity.noContent().build();
    }
}
