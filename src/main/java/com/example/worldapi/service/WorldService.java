// Simple pass-through services for clarity and future growth.
package com.example.worldapi.service;

import com.example.worldapi.domain.City;
import com.example.worldapi.domain.Country;
import com.example.worldapi.domain.CountryLanguage;
import com.example.worldapi.domain.CountryLanguageId;
import com.example.worldapi.repository.CityRepository;
import com.example.worldapi.repository.CountryLanguageRepository;
import com.example.worldapi.repository.CountryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WorldService {

    private final CountryRepository countryRepository;
    private final CityRepository cityRepository;
    private final CountryLanguageRepository countryLanguageRepository;

    // Country
    public List<Country> getCountries() { return countryRepository.findAll(); }
    public Optional<Country> getCountry(String code) { return countryRepository.findById(code); }
    public Country saveCountry(Country c) { return countryRepository.save(c); }
    public void deleteCountry(String code) { countryRepository.deleteById(code); }

    // City
    public List<City> getCities() { return cityRepository.findAll(); }
    public Optional<City> getCity(Long id) { return cityRepository.findById(id); }
    public City saveCity(City c) { return cityRepository.save(c); }
    public void deleteCity(Long id) { cityRepository.deleteById(id); }
    public List<City> getCitiesByCountry(String countryCode) { return cityRepository.findByCountryCode(countryCode); }

    // CountryLanguage
    public List<CountryLanguage> getLanguages() { return countryLanguageRepository.findAll(); }
    public Optional<CountryLanguage> getLanguage(CountryLanguageId id) { return countryLanguageRepository.findById(id); }
    public CountryLanguage saveLanguage(CountryLanguage cl) { return countryLanguageRepository.save(cl); }
    public void deleteLanguage(CountryLanguageId id) { countryLanguageRepository.deleteById(id); }
    public List<CountryLanguage> getLanguagesByCountry(String code) { return countryLanguageRepository.findByIdCountryCode(code); }
}
