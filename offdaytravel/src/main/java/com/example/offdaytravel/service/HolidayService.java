package com.example.offdaytravel.service;
import com.example.offdaytravel.dto.holiday.HolidayApiResponseDto;

public interface HolidayService {

    HolidayApiResponseDto getHolidays(String country, Integer year, Boolean pretty);
}