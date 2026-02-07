package com.example.Toda.service;

import com.example.Toda.DTO.RegisterRequest;
import com.example.Toda.DTO.authResponse;
import com.example.Toda.Entity.Role;
import com.example.Toda.Entity.UserEntity;
import com.example.Toda.Entity.UserPrincipal;
import com.example.Toda.exception.UserAlreadyExistsException;
import com.example.Toda.repo.UserRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("authService Unit Test")
class authServiceTest {
    @Mock
    private  UserRepo userRepo;
    @Mock
    private  PasswordEncoder passwordEncoder;
    @Mock
    private  JWTService jwtService;
    @InjectMocks
    private  authService authService;

    @Test
    void shouldCreateUser_EmailNotFound() {
        RegisterRequest request =
                new RegisterRequest("amr", "amr@mail.com", "123456");

        when(userRepo.findByEmail(request.email()))
                .thenReturn(Optional.empty());

        when(passwordEncoder.encode("123456"))
                .thenReturn("encoded_pass");

        when(jwtService.generateToken(
                anyMap(),
                any(UserPrincipal.class)
        )).thenReturn("fake-jwt-token");



        authResponse response = authService.signUp(request);


        assertNotNull(response);
        assertEquals("fake-jwt-token", response.getToken());

        verify(userRepo).save(any(UserEntity.class));


    }

    @Test
    void shouldNotCreateUser_EmailFounded() {
        RegisterRequest request =
                new RegisterRequest("amr", "amr@mail.com", "123456");

        when(userRepo.findByEmail(request.email()))
                .thenReturn(Optional.of (new UserEntity()));
        assertThrows(UserAlreadyExistsException.class, () -> {
            authService.signUp(request);
        });
        verify(userRepo, never()).save(any(UserEntity.class));



    }
}