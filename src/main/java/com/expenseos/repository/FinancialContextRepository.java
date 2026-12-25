package com.expenseos.repository;

import com.expenseos.entity.FinancialContext;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FinancialContextRepository
        extends JpaRepository<FinancialContext, String> {

}