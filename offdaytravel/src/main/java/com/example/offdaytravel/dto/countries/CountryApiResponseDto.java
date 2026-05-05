package com.example.offdaytravel.dto.countries;

import lombok.Data;
import java.util.List;

@Data
public class CountryApiResponseDto {
    private Integer status;
    private ApiRequestsDto requests;
    private List<CountryDto> countries;
}
