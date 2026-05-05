package com.example.offdaytravel.dto.workday;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkdayApiResponseDto {

    private Integer status;

    private WorkdayRequestsDto requests;

    private WorkdayDto workday;
}