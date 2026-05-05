package com.example.offdaytravel.controller;

import com.example.offdaytravel.service.CountryService;
import com.example.offdaytravel.dto.countries.CountryApiResponseDto;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/countries")
@RequiredArgsConstructor
@CrossOrigin("*")
public class CountryController {

    private final CountryService countryService;

    @GetMapping
    public CountryApiResponseDto getCountries() {
        return countryService.getCountries();
    }
}