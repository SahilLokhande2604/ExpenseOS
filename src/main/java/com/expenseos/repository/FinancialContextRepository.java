package com.expenseos.repository;

import com.expenseos.entity.AppUser;
import com.expenseos.entity.FinancialContext;
import com.expenseos.enums.ContextStatus;
import com.expenseos.enums.ContextType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FinancialContextRepository extends JpaRepository<FinancialContext, String> {

    Optional<FinancialContext> findByContextId(String contextId);

    boolean existsByCreatedBy_UserIdAndContextTypeAndContextStatus(
            String userId,
            ContextType contextType,
            ContextStatus contextStatus
    );

    Optional<FinancialContext> findByCreatedBy_UserIdAndContextTypeAndContextStatus(
            String userId,
            ContextType contextType,
            ContextStatus contextStatus
    );

//    Optional<FinancialContext> findByOwnerAndContextTypeAndContextStatus(
//            AppUser owner,
//            ContextType contextType,
//            ContextStatus contextStatus
//    );

}