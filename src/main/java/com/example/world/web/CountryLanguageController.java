package com.example.world.web;

import com.example.world.model.CountryLanguage;
import com.example.world.model.CountryLanguageId;
import com.example.world.repo.CountryLanguageRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/languages")
public class CountryLanguageController {

    private final CountryLanguageRepository repo;

    public CountryLanguageController(CountryLanguageRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<CountryLanguage> all() {
        return repo.findAll();
    }

    @GetMapping("/{countryCode}/{language}")
    public ResponseEntity<CountryLanguage> one(@PathVariable String countryCode, @PathVariable String language) {
        return repo.findById(new CountryLanguageId(countryCode, language))
                .map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CountryLanguage> create(@Valid @RequestBody CountryLanguage cl) {
        if (repo.existsById(cl.getId())) return ResponseEntity.badRequest().build();
        return ResponseEntity.ok(repo.save(cl));
    }

    @PutMapping("/{countryCode}/{language}")
    public ResponseEntity<CountryLanguage> update(@PathVariable String countryCode, @PathVariable String language,
                                                  @Valid @RequestBody CountryLanguage cl) {
        CountryLanguageId id = new CountryLanguageId(countryCode, language);
        return repo.findById(id).map(existing -> {
            cl.setId(id);
            return ResponseEntity.ok(repo.save(cl));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{countryCode}/{language}")
    public ResponseEntity<Void> delete(@PathVariable String countryCode, @PathVariable String language) {
        CountryLanguageId id = new CountryLanguageId(countryCode, language);
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
