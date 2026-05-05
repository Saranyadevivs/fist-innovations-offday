package com.example.offdaytravel.controller;
import com.example.offdaytravel.dto.holiday.HolidayApiResponseDto;
import com.example.offdaytravel.service.HolidayService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/holidays")
@RequiredArgsConstructor
@CrossOrigin("*")
public class HolidayController {

    private final HolidayService holidayService;

    @GetMapping
    public HolidayApiResponseDto getHolidays(
            @RequestParam(defaultValue = "IN") String country,
            @RequestParam(defaultValue = "2025") Integer year,
            @RequestParam(defaultValue = "true") Boolean pretty
    ) {
        return holidayService.getHolidays(country, year, pretty);
    }
}