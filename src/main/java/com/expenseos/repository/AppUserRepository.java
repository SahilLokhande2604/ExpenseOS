package com.expenseos.repository;

import com.expenseos.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, String> {

    boolean existsByMobileNumber(String mobileNumber);

    boolean existsByEmail(String email);

    Optional<AppUser> findByMobileNumber(String mobileNumber);

    @Modifying
    @Query("""
       UPDATE AppUser u
       SET u.lastLoginAt = :lastLoginAt
       WHERE u.userId = :userId
       """)
    int updateLastLoginAt(
            @Param("userId") String userId,
            @Param("lastLoginAt") LocalDateTime lastLoginAt
    );

    Optional<AppUser> findByUserId(String userId);

}