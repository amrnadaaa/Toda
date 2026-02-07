package com.example.Toda.service;

import com.example.Toda.Entity.UserEntity;
import com.example.Toda.repo.UserRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomUserDetailsServiceTest {
    @Mock
    private UserRepo userRepo;
    @InjectMocks
    private CustomUserDetailsService userDetailsService;

    @Test
    void shouldReturnUserFromDatabase() {

        String email = "amr@mail.com";

        UserEntity user = new UserEntity();
        user.setEmail(email);
        user.setPassword("123456");
        user.setUsername("amr");

        when(userRepo.findByEmail(email))
                .thenReturn(Optional.of(user));


        UserDetails userDetails = userDetailsService.loadUserByUsername(email);

        assertNotNull(userDetails);
        assertEquals(email, userDetails.getUsername());

        verify(userRepo).findByEmail(email);

    }
    @Test
    void shouldThrowException_whenEmailNotFound() {

        String email = "notfound@mail.com";

        when(userRepo.findByEmail(email))
                .thenReturn(Optional.empty());

        assertThrows(UsernameNotFoundException.class, () -> {
            userDetailsService.loadUserByUsername(email);
        });
    }


}