package com.expenseos.service;

import com.expenseos.security.CustomUserDetails;

public interface JwtService {

    String generateToken(CustomUserDetails userDetails);

    String extractUserId(String token);

    boolean isTokenValid(
            String token,
            CustomUserDetails userDetails
    );

}