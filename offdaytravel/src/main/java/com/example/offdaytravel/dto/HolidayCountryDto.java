package com.example.offdaytravel.dto;

import lombok.Data;
import java.util.List;

@Data
public class HolidayCountryDto {
    private String code;
    private String name;
    private List<String> languages;
    private HolidayCodesDto codes;
    private List<HolidayCurrencyDto> currencies;
    private String flag;
    private List<HolidaySubdivisionDto> subdivisions;
    private List<HolidayWeekendDto> weekend;
}
