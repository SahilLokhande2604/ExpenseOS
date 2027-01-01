package com.expenseos.service;

import com.expenseos.entity.AppUser;

public interface ContextInitializationService {

    void createPersonalContext(AppUser user);

}