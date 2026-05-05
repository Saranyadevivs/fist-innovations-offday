package com.example.offdaytravel.dto.workday;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkdayRequestsDto {

    private Integer used;

    private Integer available;

    private String resets;
}
