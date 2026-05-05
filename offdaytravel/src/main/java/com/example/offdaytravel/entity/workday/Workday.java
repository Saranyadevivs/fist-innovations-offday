package com.example.offdaytravel.entity.workday;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "holiday_workdays")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Workday {

    @Id
    @Column(name = "workday_date", nullable = false, length = 20)
    private String date;

    @Column(name = "weekday_name")
    private String weekdayName;

    @Column(name = "weekday_numeric", length = 5)
    private String weekdayNumeric;

    @Column(name = "country_code", length = 10)
    private String countryCode;
}