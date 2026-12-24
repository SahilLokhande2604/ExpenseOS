package com.expenseos.service;

import com.expenseos.dto.request.auth.LoginRequest;
import com.expenseos.dto.request.auth.RegisterRequest;
import com.expenseos.dto.response.auth.LoginResponse;
import com.expenseos.dto.response.auth.RegisterResponse;

public interface AuthenticationService {

    RegisterResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

}