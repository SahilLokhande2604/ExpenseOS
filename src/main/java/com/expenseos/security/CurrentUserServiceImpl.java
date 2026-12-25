package com.expenseos.security;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class CurrentUserServiceImpl implements CurrentUserService {

    @Override
    public CustomUserDetails getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        if (authentication == null
                || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {

            throw new RuntimeException("No authenticated user found.");

        }

        Object principal = authentication.getPrincipal();

        if (!(principal instanceof CustomUserDetails userDetails)) {

            throw new RuntimeException("Invalid authenticated user.");

        }

        return userDetails;

    }

    @Override
    public String getCurrentUserId() {

        return getCurrentUser().getUserId();

    }

    @Override
    public String getCurrentMobileNumber() {

        return getCurrentUser().getMobileNumber();

    }

}