package com.example.worldapi.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "countrylanguage")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CountryLanguage {

    @EmbeddedId
    private CountryLanguageId id;

    @Column(name = "is_official")
    private Boolean isOfficial;

    @Column(name = "percentage", precision = 5, scale = 2)
    private BigDecimal percentage;
}
