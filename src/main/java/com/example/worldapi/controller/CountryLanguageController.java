package com.example.worldapi.controller;

import com.example.worldapi.domain.CountryLanguage;
import com.example.worldapi.domain.CountryLanguageId;
import com.example.worldapi.service.WorldService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/country-languages")
@RequiredArgsConstructor
public class CountryLanguageController {

    private final WorldService service;

    @GetMapping
    public List<CountryLanguage> all() {
        return service.getLanguages();
    }

    @GetMapping("{countryCode}/{language}")
    public ResponseEntity<CountryLanguage> one(@PathVariable String countryCode, @PathVariable String language) {
        CountryLanguageId id = new CountryLanguageId(countryCode, language);
        return service.getLanguage(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CountryLanguage> create(@Valid @RequestBody CountryLanguage cl) {
        CountryLanguage saved = service.saveLanguage(cl);
        String location = String.format("/api/country-languages/%s/%s", 
            saved.getId().getCountryCode(), saved.getId().getLanguage());
        return ResponseEntity.created(URI.create(location)).body(saved);
    }

    @PutMapping("{countryCode}/{language}")
    public ResponseEntity<CountryLanguage> update(@PathVariable String countryCode, @PathVariable String language,
                                                  @Valid @RequestBody CountryLanguage cl) {
        cl.setId(new CountryLanguageId(countryCode, language));
        CountryLanguage saved = service.saveLanguage(cl);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("{countryCode}/{language}")
    public ResponseEntity<Void> delete(@PathVariable String countryCode, @PathVariable String language) {
        service.deleteLanguage(new CountryLanguageId(countryCode, language));
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/by-country/{code}")
    public List<CountryLanguage> byCountry(@PathVariable String code) {
        return service.getLanguagesByCountry(code);
    }
}
