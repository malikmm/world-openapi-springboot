package com.example.worldapi.repository;

import com.example.worldapi.domain.City;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CityRepository extends JpaRepository<City, Long> {
    List<City> findByCountryCode(String countryCode);
}
