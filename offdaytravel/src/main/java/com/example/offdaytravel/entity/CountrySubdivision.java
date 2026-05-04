package com.example.offdaytravel.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "country_subdivisions")
@Getter
@Setter
public class CountrySubdivision {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "subdivision_code")
    private String code;

    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_id", nullable = false)
    private Country country;

    @OneToMany(
            mappedBy = "subdivision",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<SubdivisionLanguage> languages = new HashSet<>();

    public void addLanguage(SubdivisionLanguage language) {
        languages.add(language);
        language.setSubdivision(this);
    }
}