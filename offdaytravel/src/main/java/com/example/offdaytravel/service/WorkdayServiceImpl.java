package com.example.offdaytravel.service;


import com.example.offdaytravel.dto.workday.WorkdayApiResponseDto;
import com.example.offdaytravel.dto.workday.WorkdayDto;
import com.example.offdaytravel.dto.workday.WeekdayDto;
import com.example.offdaytravel.entity.workday.Workday;
import com.example.offdaytravel.repository.WorkdayRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkdayServiceImpl implements WorkdayService {

    private final RestTemplate restTemplate;
    private final WorkdayRepository workdayRepository;

    @Value("${holiday.api.base-url}")
    private String baseUrl;

    @Value("${holiday.api.key}")
    private String apiKey;

    @Override
    public WorkdayApiResponseDto syncWorkday(String country, String start, Boolean pretty) {

        String url = UriComponentsBuilder
                .fromUriString(baseUrl + "/workday")
                .queryParam("country", country)
                .queryParam("start", start)
                .queryParam("key", apiKey)
                .queryParam("pretty", pretty != null && pretty)
                .build()
                .toUriString();

        WorkdayApiResponseDto apiResponse =
                restTemplate.getForObject(url, WorkdayApiResponseDto.class);

        if (apiResponse == null || apiResponse.getWorkday() == null) {
            throw new RuntimeException("No workday response received from HolidayAPI");
        }

        Workday entity = toEntity(apiResponse.getWorkday(), country);
        workdayRepository.save(entity);

        return apiResponse;
    }

    @Override
    public List<WorkdayDto> getAllWorkdays() {
        return workdayRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public WorkdayDto getWorkdayByDate(String date) {
        Workday workday = workdayRepository.findById(date)
                .orElseThrow(() -> new RuntimeException("Workday not found with date: " + date));

        return toDto(workday);
    }

    private Workday toEntity(WorkdayDto dto, String country) {
        return Workday.builder()
                .date(dto.getDate())
                .weekdayName(dto.getWeekday() != null ? dto.getWeekday().getName() : null)
                .weekdayNumeric(dto.getWeekday() != null ? dto.getWeekday().getNumeric() : null)
                .countryCode(country)
                .build();
    }

    private WorkdayDto toDto(Workday entity) {
        return WorkdayDto.builder()
                .date(entity.getDate())
                .weekday(
                        WeekdayDto.builder()
                                .name(entity.getWeekdayName())
                                .numeric(entity.getWeekdayNumeric())
                                .build()
                )
                .build();
    }
}
