package com.example.demo.client;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.AuthResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "Toda-service",url = "http://localhost:8080")
public interface userClient {
    @PostMapping("/api/auth/checkToken")
    ApiResponse<AuthResponse> checkToken(@RequestHeader("Authorization") String token);
}
