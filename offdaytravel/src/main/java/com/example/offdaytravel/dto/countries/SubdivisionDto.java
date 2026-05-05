package com.example.offdaytravel.dto.countries;

import lombok.Data;
import java.util.List;

@Data
public class SubdivisionDto {
    private String code;
    private String name;
    private List<String> languages;
}
