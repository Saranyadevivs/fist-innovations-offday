package com.example.offdaytravel.dto;

import lombok.Data;
import java.util.List;

@Data
public class HolidayCountriesResponseDto {
    private int status;
    private String warning;
    private List<HolidayCountryDto> countries;
}
