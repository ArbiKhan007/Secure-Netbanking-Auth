package com.example.authenservice.controllers;

import com.example.authenservice.dto.LoginRequestDto;
import com.example.authenservice.dto.LoginSuccessResponse;
import com.example.authenservice.dto.PasswordUpdateRequest;
import com.example.authenservice.model.UserAuth;
import com.example.authenservice.security.JwtUtil;
import com.example.authenservice.services.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/auth")
public class AuthController {
    private final AuthService authService;
    private final JwtUtil jwtUtil;

    AuthController(AuthService authService, JwtUtil jwtUtil){
        this.authService=authService;
        this.jwtUtil=jwtUtil;
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createAuth(@RequestParam String customerId){
        authService.createNewAuth(customerId);
        return ResponseEntity.status(HttpStatus.OK).body("UserAuth credentials successfully created");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequestDto loginRequestDto){
        UserAuth userAuth=authService.login(loginRequestDto.getCustomerId(), loginRequestDto.getPassword());
        String token = jwtUtil.generateToken(userAuth.getUserId(), userAuth.getRoles());
        return ResponseEntity.ok(LoginSuccessResponse.builder().token(token).build());
    }

//    @PostMapping("/update-password")
//    public ResponseEntity<?> updatePassword(@Valid @RequestBody PasswordUpdateRequest passwordUpdateRequest){
//        return ResponseEntity.ok(authService.updatePassword(passwordUpdateRequest.getCustomerId(), passwordUpdateRequest.getNewPassword()));
//    }
}
