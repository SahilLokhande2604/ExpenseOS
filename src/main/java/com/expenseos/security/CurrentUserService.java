package com.expenseos.security;

public interface CurrentUserService {

    CustomUserDetails getCurrentUser();

    String getCurrentUserId();

    String getCurrentMobileNumber();

}