package com.expenseos.service;

import com.expenseos.entity.AppUser;

public interface UserResolverService {

    /**
     * Returns an existing registered/virtual user.
     * Creates a new virtual user if the mobile number does not exist.
     */
    AppUser resolveUser(String mobileNumber);

    /**
     * Returns the authenticated user.
     * Throws exception if user does not exist.
     */
    AppUser getRegisteredUser(String userId);

}