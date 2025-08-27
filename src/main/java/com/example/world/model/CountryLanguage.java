package com.example.world.model;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "country_language")
public class CountryLanguage {

    @EmbeddedId
    private CountryLanguageId id;

    @Column(name = "is_official", nullable = false)
    private boolean isOfficial;

    private Double percentage;
}
