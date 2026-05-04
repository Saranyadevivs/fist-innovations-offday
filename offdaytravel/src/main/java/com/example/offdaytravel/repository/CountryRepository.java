package com.example.offdaytravel.repository;

import com.example.offdaytravel.entity.Country;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CountryRepository extends JpaRepository<Country, Long> {

    @EntityGraph(attributePaths = {
            "languages",
            "currencies",
            "subdivisions",
            "subdivisions.languages",
            "weekendDays"
    })
    Optional<Country> findByCodeIgnoreCase(String code);

    @EntityGraph(attributePaths = {
            "languages",
            "currencies",
            "subdivisions",
            "subdivisions.languages",
            "weekendDays"
    })
    List<Country> findByNameContainingIgnoreCase(String name);

    boolean existsByCodeIgnoreCase(String code);
}