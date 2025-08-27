package com.example.worldapi.controller;

import com.example.worldapi.domain.Country;
import com.example.worldapi.service.WorldService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/countries")
@RequiredArgsConstructor
public class CountryController {

    private final WorldService service;

    @GetMapping
    public List<Country> all() {
        return service.getCountries();
    }

    @GetMapping("{code}")
    public ResponseEntity<Country> one(@PathVariable String code) {
        return service.getCountry(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Country> create(@Valid @RequestBody Country country) {
        Country saved = service.saveCountry(country);
        return ResponseEntity.created(URI.create("/api/countries/" + saved.getCode())).body(saved);
    }

    @PutMapping("{code}")
    public ResponseEntity<Country> update(@PathVariable String code, @Valid @RequestBody Country country) {
        country.setCode(code);
        Country saved = service.saveCountry(country);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("{code}")
    public ResponseEntity<Void> delete(@PathVariable String code) {
        service.deleteCountry(code);
        return ResponseEntity.noContent().build();
    }
}
