package com.expenseos.service;

import com.expenseos.entity.LedgerEntry;
import com.expenseos.entity.NetBalance;

import java.util.List;

public interface NetBalanceService {

    void applyLedgerEntries(
            List<LedgerEntry> ledgerEntries
    );

    NetBalance getNetBalance(
            String contextId,
            String userId
    );

}