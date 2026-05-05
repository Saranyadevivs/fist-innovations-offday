package com.example.offdaytravel.service;


import com.example.offdaytravel.dto.workday.WorkdayApiResponseDto;
import com.example.offdaytravel.dto.workday.WorkdayDto;

import java.util.List;

public interface WorkdayService {

    WorkdayApiResponseDto syncWorkday(String country, String start, Boolean pretty);

    List<WorkdayDto> getAllWorkdays();

    WorkdayDto getWorkdayByDate(String date);
}