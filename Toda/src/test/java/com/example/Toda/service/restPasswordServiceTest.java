package com.example.Toda.service;

import com.example.Toda.Entity.UserEntity;
import com.example.Toda.exception.UserNotFoundException;
import com.example.Toda.repo.UserRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class restPasswordServiceTest {
    @Mock
    private UserRepo userRepo;
    @Mock
    private BCryptPasswordEncoder bCryptPasswordEncoder;
    @InjectMocks
    private restPasswordService restPasswordService;

    @Test
    void shouldResetPassword_WhenUserExists() {

        String email = "amr@mail.com";
        String newPassword = "123456";

        UserEntity user = new UserEntity();
        user.setEmail(email);
        user.setPassword("oldPass");

        when(userRepo.findByEmail(email))
                .thenReturn(Optional.of(user));

        when(bCryptPasswordEncoder.encode(newPassword))
                .thenReturn("encodedPass");


        restPasswordService.ResetPassword(email, newPassword);

        assertEquals("encodedPass", user.getPassword());

        verify(userRepo).save(user);
    }
    @Test
    void shouldThrowException_WhenUserNotFound() {
        // given
        String email = "notfound@mail.com";

        when(userRepo.findByEmail(email))
                .thenReturn(Optional.empty());

        // when + then
        assertThrows(UserNotFoundException.class, () -> {
            restPasswordService.ResetPassword(email, "123456");
        });

        verify(userRepo, never()).save(any());
    }


}