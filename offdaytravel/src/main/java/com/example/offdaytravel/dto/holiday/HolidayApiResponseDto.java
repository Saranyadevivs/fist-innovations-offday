package com.example.offdaytravel.dto.holiday;

import com.example.offdaytravel.dto.countries.ApiRequestsDto;
import lombok.Data;

import java.util.List;

@Data
public class HolidayApiResponseDto {

    private Integer status;

    private String warning;

    private ApiRequestsDto requests;

    private List<HolidayDto> holidays;
}
