package com.example.offdaytravel.dto.countries;

import com.example.offdaytravel.dto.WeekendDto;
import lombok.Data;
import java.util.List;

@Data
public class CountryDto {
    private String code;
    private String name;
    private CountryCodeDto codes;
    private List<String> languages;
    private List<CurrencyDto> currencies;
    private String flag;
    private List<SubdivisionDto> subdivisions;
    private List<WeekendDto> weekend;
}
