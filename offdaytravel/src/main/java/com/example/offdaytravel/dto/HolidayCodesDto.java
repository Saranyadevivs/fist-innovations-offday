package com.example.offdaytravel.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class HolidayCodesDto {
    @JsonProperty("alpha-2")
    private String alpha2;
    @JsonProperty("alpha-3")
    private String alpha3;
    private String numeric;
}
