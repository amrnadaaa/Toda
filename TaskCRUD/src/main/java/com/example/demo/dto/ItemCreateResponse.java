package com.example.demo.dto;

import java.util.Date;

public record ItemCreateResponse(
        String title,
        Date CreateAt

) {
}
