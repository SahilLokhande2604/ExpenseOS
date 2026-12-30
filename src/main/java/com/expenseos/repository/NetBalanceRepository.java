package com.expenseos.repository;

import com.expenseos.entity.NetBalance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface NetBalanceRepository
        extends JpaRepository<NetBalance, String> {

    Optional<NetBalance> findByContext_ContextIdAndUser_UserId(
            String contextId,
            String userId
    );

    List<NetBalance> findByContext_ContextId(
            String contextId
    );

}