package com.example.worldapi.controller;

import com.example.worldapi.domain.City;
import com.example.worldapi.service.WorldService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/cities")
@RequiredArgsConstructor
public class CityController {

    private final WorldService service;

    @GetMapping
    public List<City> all() {
        return service.getCities();
    }

    @GetMapping("{id}")
    public ResponseEntity<City> one(@PathVariable Long id) {
        return service.getCity(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<City> create(@Valid @RequestBody City city) {
        City saved = service.saveCity(city);
        return ResponseEntity.created(URI.create("/api/cities/" + saved.getId())).body(saved);
    }

    @PutMapping("{id}")
    public ResponseEntity<City> update(@PathVariable Long id, @Valid @RequestBody City city) {
        city.setId(id);
        City saved = service.saveCity(city);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteCity(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/by-country/{code}")
    public List<City> byCountry(@PathVariable String code) {
        return service.getCitiesByCountry(code);
    }
}
