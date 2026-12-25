package com.expenseos.service.impl;

import com.expenseos.entity.AppUser;
import com.expenseos.enums.AccountStatus;
import com.expenseos.enums.RegistrationStatus;
import com.expenseos.exception.ResourceNotFoundException;
import com.expenseos.repository.AppUserRepository;
import com.expenseos.service.UserResolverService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class UserResolverServiceImpl implements UserResolverService {

    private final AppUserRepository appUserRepository;

    @Override
    public AppUser resolveUser(String mobileNumber) {

        return appUserRepository.findByMobileNumber(mobileNumber)
                .orElseGet(() -> createVirtualUser(mobileNumber));
    }

    @Override
    public AppUser getRegisteredUser(String userId) {

        return appUserRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found."
                        ));
    }

    private AppUser createVirtualUser(String mobileNumber) {

        AppUser user = new AppUser();

        user.setUserId(UUID.randomUUID().toString());
        user.setMobileNumber(mobileNumber);

        /*
         * User will complete registration later.
         */
        user.setRegistrationStatus(RegistrationStatus.PENDING);

        user.setAccountStatus(AccountStatus.ACTIVE);

        /*
         * No password until registration.
         */
        user.setPasswordHash("");

        return appUserRepository.save(user);
    }

}