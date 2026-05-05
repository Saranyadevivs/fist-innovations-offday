package com.example.offdaytravel.controller;


import com.example.offdaytravel.dto.workday.WorkdayApiResponseDto;
import com.example.offdaytravel.dto.workday.WorkdayDto;
import com.example.offdaytravel.service.WorkdayService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workday")
@RequiredArgsConstructor
@CrossOrigin("*")
public class WorkdayController {

    private final WorkdayService workdayService;

    @GetMapping("/sync")
    public WorkdayApiResponseDto syncWorkday(
            @RequestParam(defaultValue = "IN") String country,
            @RequestParam(defaultValue = "2025-05-09") String start,
            @RequestParam(defaultValue = "true") Boolean pretty
    ) {
        return workdayService.syncWorkday(country, start, pretty);
    }

    @GetMapping
    public List<WorkdayDto> getAllWorkdays() {
        return workdayService.getAllWorkdays();
    }

    @GetMapping("/{date}")
    public WorkdayDto getWorkdayByDate(@PathVariable String date) {
        return workdayService.getWorkdayByDate(date);
    }
}