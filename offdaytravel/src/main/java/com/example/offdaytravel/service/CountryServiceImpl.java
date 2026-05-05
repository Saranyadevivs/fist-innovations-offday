package com.example.offdaytravel.service;

import com.example.offdaytravel.dto.countries.CountryApiResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class CountryServiceImpl implements CountryService {

    private final WebClient webClient;

    @Value("${holiday.api.base-url}")
    private String baseUrl;

    @Value("${holiday.api.key}")
    private String apiKey;

    @Override
    public CountryApiResponseDto getCountries() {
        return webClient.get()
                .uri(baseUrl + "/countries?pretty&key=" + apiKey)
                .retrieve()
                .bodyToMono(CountryApiResponseDto.class)
                .block();
    }
}