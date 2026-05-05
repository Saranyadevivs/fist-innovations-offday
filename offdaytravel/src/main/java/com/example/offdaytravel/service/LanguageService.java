package com.example.offdaytravel.service;


import com.example.offdaytravel.dto.language.LanguageApiResponseDto;

public interface LanguageService {

    LanguageApiResponseDto getLanguages(Boolean pretty);
}
