package com.example.offdaytravel.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SyncResponseDto {

    private String message;

    private int totalFromApi;

    private int insertedOrUpdated;
}