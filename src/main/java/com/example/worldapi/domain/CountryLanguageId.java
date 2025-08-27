package com.example.worldapi.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CountryLanguageId implements Serializable {
    @Column(name = "country_code", length = 3)
    private String countryCode;

    @Column(name = "language")
    private String language;
}
