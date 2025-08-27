package com.example.world.repo;

import com.example.world.model.CountryLanguage;
import com.example.world.model.CountryLanguageId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryLanguageRepository extends JpaRepository<CountryLanguage, CountryLanguageId> {}
