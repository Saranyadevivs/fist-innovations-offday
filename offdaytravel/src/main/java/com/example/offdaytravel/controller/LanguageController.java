package com.example.offdaytravel.controller;


import com.example.offdaytravel.dto.language.LanguageApiResponseDto;
import com.example.offdaytravel.service.LanguageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/languages")
@RequiredArgsConstructor
@CrossOrigin("*")
public class LanguageController {

    private final LanguageService languageService;

    @GetMapping
    public LanguageApiResponseDto getLanguages(
            @RequestParam(defaultValue = "true") Boolean pretty
    ) {
        return languageService.getLanguages(pretty);
    }
}
