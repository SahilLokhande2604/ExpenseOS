package com.expenseos.service.impl;

import com.expenseos.config.JwtProperties;
import com.expenseos.dto.request.auth.LoginRequest;
import com.expenseos.dto.request.auth.RegisterRequest;
import com.expenseos.dto.response.auth.LoginResponse;
import com.expenseos.dto.response.auth.LoginUserResponse;
import com.expenseos.dto.response.auth.RegisterResponse;
import com.expenseos.entity.AppUser;
import com.expenseos.enums.RegistrationStatus;
import com.expenseos.exception.auth.UserAlreadyExistsException;
import com.expenseos.mapper.UserMapper;
import com.expenseos.repository.AppUserRepository;
import com.expenseos.security.CustomUserDetails;
import com.expenseos.service.AuthenticationService;
import com.expenseos.service.ContextInitializationService;
import com.expenseos.service.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class AuthenticationServiceImpl implements AuthenticationService {

    private final AppUserRepository appUserRepository;

    private final UserMapper userMapper;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    private final JwtProperties jwtProperties;

    private final ContextInitializationService contextInitializationService;

    @Override
    public RegisterResponse register(RegisterRequest request) {

        log.info(
                "Registration request received for mobile number: {}",
                request.getMobileNumber()
        );

        /*
         * Check if user already exists with this mobile number.
         */
        AppUser existingUser = appUserRepository
                .findByMobileNumber(request.getMobileNumber())
                .orElse(null);

        /*
         * Email must always be unique.
         */
        if (request.getEmail() != null
                && !request.getEmail().isBlank()
                && appUserRepository.existsByEmail(request.getEmail())) {

            throw new UserAlreadyExistsException(
                    "Email is already registered."
            );
        }

        /*
         * CASE 1
         * Brand new user.
         */
        if (existingUser == null) {

            String encodedPassword =
                    passwordEncoder.encode(request.getPassword());

            AppUser appUser =
                    userMapper.toEntity(
                            request,
                            encodedPassword
                    );

            AppUser savedUser =
                    appUserRepository.save(appUser);

            log.info(
                    "New user registered successfully. User Id : {}",
                    savedUser.getUserId()
            );

            contextInitializationService.createPersonalContext(savedUser);

            return userMapper.toRegisterResponse(savedUser);
        }

        /*
         * CASE 2
         * Virtual user -> Complete registration.
         */
        if (existingUser.getRegistrationStatus() == RegistrationStatus.PENDING) {

            existingUser.setDisplayName(request.getDisplayName());

            existingUser.setEmail(request.getEmail());

            existingUser.setPasswordHash(
                    passwordEncoder.encode(request.getPassword())
            );

            existingUser.setRegistrationStatus(
                    RegistrationStatus.REGISTERED
            );

            existingUser.setUpdatedAt(LocalDateTime.now());

            AppUser savedUser =
                    appUserRepository.save(existingUser);

            log.info(
                    "Virtual user completed registration. User Id : {}",
                    savedUser.getUserId()
            );

            contextInitializationService.createPersonalContext(savedUser);

            return userMapper.toRegisterResponse(savedUser);
        }

        /*
         * CASE 3
         * Already registered.
         */
        throw new UserAlreadyExistsException(
                "Mobile number is already registered."
        );
    }

    @Override
    @Transactional
    public LoginResponse login(LoginRequest request) {

        log.info(
                "Login request received for mobile number : {}",
                request.getMobileNumber()
        );

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getMobileNumber(),
                                request.getPassword()
                        )
                );

        CustomUserDetails userDetails =
                (CustomUserDetails) authentication.getPrincipal();

        appUserRepository.updateLastLoginAt(
                userDetails.getUserId(),
                LocalDateTime.now()
        );

        String accessToken =
                jwtService.generateToken(userDetails);

        log.info(
                "User logged in successfully. User Id : {}",
                userDetails.getUserId()
        );

        return LoginResponse.builder()
                .accessToken(accessToken)
                .tokenType("Bearer")
                .expiresInMilliSeconds(jwtProperties.getExpiration())
                .user(
                        LoginUserResponse.builder()
                                .userId(userDetails.getUserId())
                                .displayName(userDetails.getDisplayName())
                                .email(userDetails.getEmail())
                                .mobileNumber(userDetails.getMobileNumber())
                                .build()
                )
                .build();

    }

}