package com.example.offdaytravel.controller;

import com.example.offdaytravel.dto.CountryResponseDto;
import com.example.offdaytravel.dto.HolidayCountriesResponseDto;
import com.example.offdaytravel.dto.SyncResponseDto;
import com.example.offdaytravel.service.HolidayCountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/countries")
@RequiredArgsConstructor
@CrossOrigin("*")
public class CountryController {

    private final HolidayCountryService countryService;

    /**
     * Returns full HolidayAPI response directly.
     */
    @GetMapping("/response")
    public HolidayCountriesResponseDto getFullHolidayApiResponse() {
        return countryService.fetchCountriesFromHolidayApi();
    }

    /**
     * Calls HolidayAPI and saves/updates countries into DB.
     */
    @PostMapping("/sync")
    public SyncResponseDto syncCountriesToDatabase() {
        return countryService.syncCountriesToDatabase();
    }

    /**
     * Returns countries from DB.
     */
    @GetMapping
    public List<CountryResponseDto> getAllCountries() {
        return countryService.getAllCountries();
    }

    /**
     * Returns country details from DB by code.
     */
    @GetMapping("/{code}")
    public CountryResponseDto getCountryByCode(@PathVariable String code) {
        return countryService.getCountryByCode(code);
    }

    /**
     * Search country by name from DB.
     */
    @GetMapping("/search")
    public List<CountryResponseDto> searchCountryByName(@RequestParam String name) {
        return countryService.searchCountryByName(name);
    }
}