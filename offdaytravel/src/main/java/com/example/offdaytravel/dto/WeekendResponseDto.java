package com.example.offdaytravel.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WeekendResponseDto {

    private String name;

    private Integer numeric;
}