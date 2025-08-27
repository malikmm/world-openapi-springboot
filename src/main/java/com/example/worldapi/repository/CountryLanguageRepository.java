package com.example.worldapi.repository;

import com.example.worldapi.domain.CountryLanguage;
import com.example.worldapi.domain.CountryLanguageId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CountryLanguageRepository extends JpaRepository<CountryLanguage, CountryLanguageId> {
    List<CountryLanguage> findByIdCountryCode(String countryCode);
}
