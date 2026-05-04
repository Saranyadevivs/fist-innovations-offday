package com.example.offdaytravel.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class SubdivisionResponseDto {

    private String code;

    private String name;

    private List<String> languages;
}