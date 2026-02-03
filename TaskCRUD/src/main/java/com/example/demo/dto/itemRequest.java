package com.example.demo.dto;

import java.util.Date;

public record itemRequest(
         String title
        , Long userId
        , String description
        , Integer priority
        , String status
) {
}
