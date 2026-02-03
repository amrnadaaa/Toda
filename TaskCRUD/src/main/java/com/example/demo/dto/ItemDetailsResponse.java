package com.example.demo.dto;

public record ItemDetailsResponse(
        String title,
        String description,
        Integer priority,
        String status
) {
}
