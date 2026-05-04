package com.example.offdaytravel.service;

import com.example.offdaytravel.dto.*;

import java.util.List;

public interface HolidayCountryService {

    HolidayCountriesResponseDto fetchCountriesFromHolidayApi();

    SyncResponseDto syncCountriesToDatabase();

    List<CountryResponseDto> getAllCountries();

    CountryResponseDto getCountryByCode(String code);

    List<CountryResponseDto> searchCountryByName(String name);
}