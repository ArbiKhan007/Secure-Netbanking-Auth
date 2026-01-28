package com.example.authenservice.services;

import com.example.authenservice.exceptions.InvalidCredentialsException;
import com.example.authenservice.exceptions.UserNotFoundException;
import com.example.authenservice.model.UserAuth;
import com.example.authenservice.repository.AuthRepository;
import com.example.authenservice.util.PasswordUtil;
import jakarta.validation.constraints.NotBlank;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuthService {
    private final AuthRepository authRepository;
    private final PasswordEncoder passwordEncoder;

    AuthService(AuthRepository authRepository, PasswordEncoder passwordEncoder){
        this.authRepository=authRepository;
        this.passwordEncoder=passwordEncoder;
    }

    public void createNewAuth(String customerId) {
        String tempPassword = PasswordUtil.generateTempPassword();

        UserAuth user = UserAuth.builder()
                .userId(customerId)
                .username(customerId)
                .passwordHash(passwordEncoder.encode(tempPassword))
                .roles(List.of("USER"))
                .enabled(true)
                .firstLogin(true)
                .createdAt(LocalDateTime.now())
                .build();

        authRepository.save(user);
        //emailService.sendTempPassword(email, tempPassword);
    }

    public UserAuth login(String custId, String password){
        UserAuth userAuth=authRepository.findById(custId).orElseThrow(
                ()-> new UserNotFoundException("User not found")
        );

        if(!passwordEncoder.matches(password, userAuth.getPasswordHash())){
            throw new InvalidCredentialsException("Invalid credentials");
        }

        return userAuth;
    }

//    public void updatePassword(@NotBlank String customerId, @NotBlank String newPassword) {
//        UserAuth userAuth=authRepository.findById(customerId).orElseThrow(
//                ()-> new UserNotFoundException("User not found")
//        );
//
//
//    }
}
