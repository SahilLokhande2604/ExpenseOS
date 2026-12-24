package com.expenseos.security;

import com.expenseos.entity.AppUser;
import com.expenseos.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final AppUserRepository appUserRepository;

    @Override
    public UserDetails loadUserByUsername(String mobileNumber)
            throws UsernameNotFoundException {

        AppUser appUser = appUserRepository
                .findByMobileNumber(mobileNumber)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "Invalid mobile number or password."
                        ));

        return new CustomUserDetails(appUser);

    }

    public UserDetails loadUserByUserId(String userId) {

        AppUser user = appUserRepository
                .findByUserId(userId)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "User not found"));

        return new CustomUserDetails(user);
    }

}