package com.example.Toda.service;

import com.example.Toda.Entity.OtpEntity;
import com.example.Toda.Entity.UserEntity;
import com.example.Toda.exception.UserNotFoundException;
import com.example.Toda.repo.OTPRepo;
import com.example.Toda.repo.UserRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class forgetPasswordServiceTest {
    @Mock
    private UserRepo userRepo;
    @Mock
    private OTPRepo otpRepo;
    @Mock
    private OtpProducer otpProducer;
    @InjectMocks
    private forgetPasswordService forgetPasswordService;

    @Test
    void shouldGenerateAndSendOtp_whenUserExists() {


        String email = "amr@mail.com";

        UserEntity user = new UserEntity();
        user.setId(1L);
        user.setEmail(email);

        when(userRepo.findByEmail(email))
                .thenReturn(Optional.of(user));

        when(otpRepo.findByUser_Id(1L))
                .thenReturn(Optional.empty());


        forgetPasswordService.sendOtp(email);

        verify(otpRepo).save(any(OtpEntity.class));
        verify(otpProducer).sendOtpMessage(eq(email), anyString());
    }
    @Test
    void shouldThrowException_whenUserNotFound() {

        String email = "notfound@mail.com";

        when(userRepo.findByEmail(email))
                .thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> {
            forgetPasswordService.sendOtp(email);
        });

        verify(otpRepo, never()).save(any());
        verify(otpProducer, never()).sendOtpMessage(any(), any());
    }
    @Test
    void shouldUpdateExistingOtp_whenOtpAlreadyExists() {

        String email = "amr@mail.com";

        UserEntity user = new UserEntity();
        user.setId(1L);
        user.setEmail(email);

        OtpEntity existingOtp = new OtpEntity();
        existingOtp.setUser(user);
        existingOtp.setOtpCode("old");

        when(userRepo.findByEmail(email))
                .thenReturn(Optional.of(user));

        when(otpRepo.findByUser_Id(1L))
                .thenReturn(Optional.of(existingOtp));

        forgetPasswordService.sendOtp(email);

        verify(otpRepo).save(existingOtp);
        verify(otpProducer).sendOtpMessage(eq(email), anyString());
    }



}