package com.example.offdaytravel.dto.holiday;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class HolidayDto {

    private String name;

    private String date;

    private String observed;

    @JsonProperty("public")
    private Boolean publicHoliday;

    private String country;

    private String uuid;

    private WeekdayDto weekday;
}
