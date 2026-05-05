package com.example.offdaytravel.dto.holiday;

import lombok.Data;

@Data
public class ApiRequestsDto {

    private Integer used;

    private Integer available;

    private String resets;
}