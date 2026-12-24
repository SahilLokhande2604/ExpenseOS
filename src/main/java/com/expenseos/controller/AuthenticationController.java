package com.expenseos.controller;

import com.expenseos.constants.ApiConstants;
import com.expenseos.dto.request.auth.LoginRequest;
import com.expenseos.dto.request.auth.RegisterRequest;
import com.expenseos.dto.response.auth.LoginResponse;
import com.expenseos.dto.response.auth.RegisterResponse;
import com.expenseos.service.AuthenticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        RegisterResponse response =
                authenticationService.register(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request){

        LoginResponse response =
                authenticationService.login(request);

        return ResponseEntity.ok(response);

    }

}