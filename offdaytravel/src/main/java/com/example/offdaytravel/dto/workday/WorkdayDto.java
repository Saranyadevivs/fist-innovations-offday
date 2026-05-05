package com.example.offdaytravel.dto.workday;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkdayDto {

    private String date;

    private WeekdayDto weekday;
}