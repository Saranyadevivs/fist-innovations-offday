package com.example.offdaytravel.service;

import com.example.offdaytravel.dto.*;
import com.example.offdaytravel.entity.*;
import com.example.offdaytravel.exception.CountryNotFoundException;
import com.example.offdaytravel.exception.HolidayApiException;
import com.example.offdaytravel.repository.CountryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HolidayCountryServiceImpl implements HolidayCountryService {

    private final WebClient webClient;
    private final CountryRepository countryRepository;

    @Value("${holidayapi.base-url}")
    private String baseUrl;

    @Value("${holidayapi.api-key}")
    private String apiKey;

    @Override
    public HolidayCountriesResponseDto fetchCountriesFromHolidayApi() {
        try {
            HolidayCountriesResponseDto response = webClient.get()
                    .uri(baseUrl + "/countries?pretty&key=" + apiKey)
                    .retrieve()
                    .bodyToMono(HolidayCountriesResponseDto.class)
                    .block();

            if (response == null) {
                throw new HolidayApiException("Empty response received from HolidayAPI");
            }

            if (response.getCountries() == null) {
                response.setCountries(new ArrayList<>());
            }

            return response;

        } catch (Exception ex) {
            throw new HolidayApiException("Failed to fetch countries from HolidayAPI: " + ex.getMessage());
        }
    }

    @Override
    @Transactional
    public SyncResponseDto syncCountriesToDatabase() {
        HolidayCountriesResponseDto apiResponse = fetchCountriesFromHolidayApi();

        List<HolidayCountryDto> apiCountries = apiResponse.getCountries();

        int savedCount = 0;

        for (HolidayCountryDto dto : apiCountries) {
            if (dto.getCode() == null || dto.getCode().isBlank()) {
                continue;
            }

            Country country = countryRepository
                    .findByCodeIgnoreCase(dto.getCode())
                    .orElse(new Country());

            mapDtoToEntity(dto, country);

            countryRepository.save(country);
            savedCount++;
        }

        return SyncResponseDto.builder()
                .message("Countries synced successfully")
                .totalFromApi(apiCountries.size())
                .insertedOrUpdated(savedCount)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<CountryResponseDto> getAllCountries() {
        return countryRepository.findAll()
                .stream()
                .map(this::mapEntityToResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CountryResponseDto getCountryByCode(String code) {
        Country country = countryRepository.findByCodeIgnoreCase(code)
                .orElseThrow(() -> new CountryNotFoundException(code));

        return mapEntityToResponseDto(country);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CountryResponseDto> searchCountryByName(String name) {
        return countryRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::mapEntityToResponseDto)
                .toList();
    }

    private void mapDtoToEntity(HolidayCountryDto dto, Country country) {
        country.setCode(dto.getCode());
        country.setName(dto.getName());
        country.setFlagUrl(dto.getFlag());

        if (dto.getCodes() != null) {
            country.setAlpha2(dto.getCodes().getAlpha2());
            country.setAlpha3(dto.getCodes().getAlpha3());
            country.setNumericCode(dto.getCodes().getNumeric());
        }

        country.clearChildData();

        if (dto.getLanguages() != null) {
            for (String lang : dto.getLanguages()) {
                CountryLanguage language = new CountryLanguage();
                language.setLanguageCode(lang);
                country.addLanguage(language);
            }
        }

        if (dto.getCurrencies() != null) {
            for (HolidayCurrencyDto currencyDto : dto.getCurrencies()) {
                CountryCurrency currency = new CountryCurrency();
                currency.setAlpha(currencyDto.getAlpha());
                country.addCurrency(currency);
            }
        }

        if (dto.getSubdivisions() != null) {
            for (HolidaySubdivisionDto subdivisionDto : dto.getSubdivisions()) {
                CountrySubdivision subdivision = new CountrySubdivision();
                subdivision.setCode(subdivisionDto.getCode());
                subdivision.setName(subdivisionDto.getName());

                if (subdivisionDto.getLanguages() != null) {
                    for (String lang : subdivisionDto.getLanguages()) {
                        SubdivisionLanguage subdivisionLanguage = new SubdivisionLanguage();
                        subdivisionLanguage.setLanguageCode(lang);
                        subdivision.addLanguage(subdivisionLanguage);
                    }
                }

                country.addSubdivision(subdivision);
            }
        }

        if (dto.getWeekend() != null) {
            for (HolidayWeekendDto weekendDto : dto.getWeekend()) {
                CountryWeekendDay weekendDay = new CountryWeekendDay();
                weekendDay.setName(weekendDto.getName());
                weekendDay.setNumeric(weekendDto.getNumeric());
                country.addWeekendDay(weekendDay);
            }
        }
    }

    private CountryResponseDto mapEntityToResponseDto(Country country) {
        List<String> languages = country.getLanguages() == null
                ? Collections.emptyList()
                : country.getLanguages()
                .stream()
                .map(CountryLanguage::getLanguageCode)
                .toList();

        List<String> currencies = country.getCurrencies() == null
                ? Collections.emptyList()
                : country.getCurrencies()
                .stream()
                .map(CountryCurrency::getAlpha)
                .toList();

        List<SubdivisionResponseDto> subdivisions = country.getSubdivisions() == null
                ? Collections.emptyList()
                : country.getSubdivisions()
                .stream()
                .map(sub -> SubdivisionResponseDto.builder()
                        .code(sub.getCode())
                        .name(sub.getName())
                        .languages(
                                sub.getLanguages() == null
                                        ? Collections.emptyList()
                                        : sub.getLanguages()
                                        .stream()
                                        .map(SubdivisionLanguage::getLanguageCode)
                                        .toList()
                        )
                        .build())
                .toList();

        List<WeekendResponseDto> weekend = country.getWeekendDays() == null
                ? Collections.emptyList()
                : country.getWeekendDays()
                .stream()
                .map(day -> WeekendResponseDto.builder()
                        .name(day.getName())
                        .numeric(day.getNumeric())
                        .build())
                .toList();

        return CountryResponseDto.builder()
                .id(country.getId())
                .code(country.getCode())
                .name(country.getName())
                .alpha2(country.getAlpha2())
                .alpha3(country.getAlpha3())
                .numericCode(country.getNumericCode())
                .flagUrl(country.getFlagUrl())
                .languages(languages)
                .currencies(currencies)
                .subdivisions(subdivisions)
                .weekend(weekend)
                .build();
    }
}