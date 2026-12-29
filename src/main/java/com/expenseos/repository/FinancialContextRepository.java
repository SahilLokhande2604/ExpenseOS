package com.expenseos.repository;

import com.expenseos.entity.FinancialContext;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FinancialContextRepository
        extends JpaRepository<FinancialContext, String> {

    Optional<FinancialContext> findByContextId(String contextId);

}