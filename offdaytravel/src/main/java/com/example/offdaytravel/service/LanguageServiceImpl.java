package com.example.offdaytravel.service;

import com.example.offdaytravel.dto.language.LanguageApiResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
@RequiredArgsConstructor
public class LanguageServiceImpl implements LanguageService {

    private final RestTemplate restTemplate;

    @Value("${holiday.api.base-url}")
    private String baseUrl;

    @Value("${holiday.api.key}")
    private String apiKey;

    @Override
    public LanguageApiResponseDto getLanguages(Boolean pretty) {

        String url = UriComponentsBuilder
                .fromUriString(baseUrl + "/languages")
                .queryParam("key", apiKey)
                .queryParam("pretty", pretty != null && pretty)
                .build()
                .toUriString();

        return restTemplate.getForObject(url, LanguageApiResponseDto.class);
    }
}
