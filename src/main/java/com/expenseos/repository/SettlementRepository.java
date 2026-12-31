package com.expenseos.repository;

import com.expenseos.entity.FinancialContext;
import com.expenseos.entity.Settlement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SettlementRepository
        extends JpaRepository<Settlement, String> {

    List<Settlement> findByContextOrderBySettlementDateDescCreatedAtDesc(
            FinancialContext context
    );
}