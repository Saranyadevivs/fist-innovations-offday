package com.example.offdaytravel.service;

import com.example.offdaytravel.dto.holiday.HolidayApiResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
@RequiredArgsConstructor
public class HolidayServiceImpl implements HolidayService {

    private final RestTemplate restTemplate;

    @Value("${holiday.api.base-url}")
    private String baseUrl;

    @Value("${holiday.api.key}")
    private String apiKey;

    @Override
    public HolidayApiResponseDto getHolidays(String country, Integer year, Boolean pretty) {

        String url = UriComponentsBuilder
                .fromUriString(baseUrl + "/holidays")
                .queryParam("country", country)
                .queryParam("year", year)
                .queryParam("key", apiKey)
                .queryParam("pretty", pretty != null && pretty)
                .build()
                .toUriString();

        return restTemplate.getForObject(url, HolidayApiResponseDto.class);
    }
}