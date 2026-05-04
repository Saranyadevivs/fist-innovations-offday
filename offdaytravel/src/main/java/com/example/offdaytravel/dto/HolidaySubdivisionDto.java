package com.example.offdaytravel.dto;

import lombok.Data;
import java.util.List;

@Data
public class HolidaySubdivisionDto {
    private String code;
    private String name;
    private List<String> languages;
}
