package com.expenseos.security;

import com.expenseos.entity.AppUser;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

@Getter
public class CustomUserDetails implements UserDetails {

    private final AppUser appUser;

    public CustomUserDetails(AppUser appUser) {
        this.appUser = appUser;
    }

    public String getUserId() {
        return appUser.getUserId();
    }

    public String getDisplayName() {
        return appUser.getDisplayName();
    }

    public String getMobileNumber() {
        return appUser.getMobileNumber();
    }

    public String getEmail() {
        return appUser.getEmail();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return Collections.emptyList();

    }

    @Override
    public String getPassword() {

        return appUser.getPasswordHash();

    }

    @Override
    public String getUsername() {

        return appUser.getMobileNumber();

    }

    @Override
    public boolean isAccountNonExpired() {

        return true;

    }

    @Override
    public boolean isAccountNonLocked() {

        return true;

    }

    @Override
    public boolean isCredentialsNonExpired() {

        return true;

    }

    @Override
    public boolean isEnabled() {

        return true;

    }

}