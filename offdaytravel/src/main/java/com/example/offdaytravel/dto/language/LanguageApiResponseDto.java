package com.example.offdaytravel.dto.language;

import lombok.Data;
import java.util.List;

@Data
public class LanguageApiResponseDto {

    private Integer status;

    private LanguageRequestsDto requests;

    private List<LanguageDto> languages;
}