package com.example.offdaytravel.dto.countries;

import lombok.Data;

@Data
public class ApiRequestsDto {
    private Integer used;
    private Integer available;
    private String resets;
}
