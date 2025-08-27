package com.example.world.model;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class CountryLanguageId implements Serializable {
    private String countryCode; // 3-char code
    private String language;    // language name
}
