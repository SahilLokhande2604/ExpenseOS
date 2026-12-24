package com.expenseos.service.impl;

import com.expenseos.config.JwtProperties;
import com.expenseos.security.CustomUserDetails;
import com.expenseos.service.JwtService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class JwtServiceImpl implements JwtService {

    private final JwtProperties jwtProperties;

    @Override
    public String generateToken(CustomUserDetails userDetails) {

        Date now = new Date();

        Date expiry = new Date(
                now.getTime() + jwtProperties.getExpiration()
        );

        Map<String, Object> claims = new HashMap<>();

        claims.put("mobileNumber", userDetails.getMobileNumber());
        claims.put("displayName", userDetails.getDisplayName());

        return Jwts.builder()
                .claims(claims)
                .subject(userDetails.getUserId())
                .issuedAt(now)
                .expiration(expiry)
                .signWith(getSigningKey())
                .compact();
    }

    @Override
    public String extractUserId(String token) {

        return extractAllClaims(token).getSubject();

    }

    @Override
    public boolean isTokenValid(
            String token,
            CustomUserDetails userDetails) {

        String tokenUserId =
                extractUserId(token);

        return tokenUserId.equals(userDetails.getUserId())
                && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {

        return extractAllClaims(token)
                .getExpiration()
                .before(new Date());

    }

    private Claims extractAllClaims(String token) {

        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

    }

    private SecretKey getSigningKey() {

        return Keys.hmacShaKeyFor(
                jwtProperties.getSecret()
                        .getBytes(StandardCharsets.UTF_8)
        );

    }

}