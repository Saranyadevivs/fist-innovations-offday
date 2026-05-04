package com.example.offdaytravel.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(
        name = "countries",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_country_code", columnNames = "code")
        }
)
@Getter
@Setter
public class Country {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 10)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(name = "alpha_2", length = 10)
    private String alpha2;

    @Column(name = "alpha_3", length = 10)
    private String alpha3;

    @Column(name = "numeric_code", length = 20)
    private String numericCode;

    @Column(name = "flag_url", columnDefinition = "TEXT")
    private String flagUrl;

    @OneToMany(
            mappedBy = "country",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<CountryLanguage> languages = new HashSet<>();

    @OneToMany(
            mappedBy = "country",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<CountryCurrency> currencies = new HashSet<>();

    @OneToMany(
            mappedBy = "country",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<CountrySubdivision> subdivisions = new HashSet<>();

    @OneToMany(
            mappedBy = "country",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<CountryWeekendDay> weekendDays = new HashSet<>();

    public void clearChildData() {
        languages.clear();
        currencies.clear();
        subdivisions.clear();
        weekendDays.clear();
    }

    public void addLanguage(CountryLanguage language) {
        languages.add(language);
        language.setCountry(this);
    }

    public void addCurrency(CountryCurrency currency) {
        currencies.add(currency);
        currency.setCountry(this);
    }

    public void addSubdivision(CountrySubdivision subdivision) {
        subdivisions.add(subdivision);
        subdivision.setCountry(this);
    }

    public void addWeekendDay(CountryWeekendDay weekendDay) {
        weekendDays.add(weekendDay);
        weekendDay.setCountry(this);
    }
}