package com.carol22.demo.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "recipes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String description;

    // 🔥 RELACIÓN CORREGIDA
    @OneToMany(mappedBy = "recipe", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Ingredient> ingredients = new ArrayList<>();

    @Column(nullable = true)
    private Double defaultMilkVolume;

    @Column(nullable = true)
    private Double defaultStarterAmount;

    @Column(nullable = true)
    private Double heatingTemperature;

    @Column(nullable = true)
    private Integer heatingDuration;

    @Column(nullable = true)
    private Double inoculationTemperature;

    @Column(nullable = true)
    private Double incubationTemperature;

    @Column(nullable = true)
    private Integer minIncubationTime;

    @Column(nullable = true)
    private Integer maxIncubationTime;

    @Column(nullable = true)
    private Integer refrigerationTime;

    @Enumerated(EnumType.STRING)
    private DifficultyLevel difficulty;

    private String tips;

    private Boolean active;

    public enum DifficultyLevel {
        BEGINNER, INTERMEDIATE, ADVANCED
    }
}