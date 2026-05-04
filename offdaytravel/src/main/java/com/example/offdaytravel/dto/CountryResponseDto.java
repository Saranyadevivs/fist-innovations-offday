package com.example.offdaytravel.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class CountryResponseDto {

    private Long id;

    private String code;

    private String name;

    private String alpha2;

    private String alpha3;

    private String numericCode;

    private String flagUrl;

    private List<String> languages;

    private List<String> currencies;

    private List<SubdivisionResponseDto> subdivisions;

    private List<WeekendResponseDto> weekend;
}