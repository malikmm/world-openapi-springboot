package com.example.world.model;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "country")
public class Country {

    @Id
    @Column(length = 3, nullable = false, unique = true)
    private String code; // e.g., 'USA', 'GBR'

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Continent continent;

    private String region;

    private Integer population;

    // Capital city id (nullable)
    private Long capital;
}
