package com.expenseos.service;

import com.expenseos.entity.LedgerEntry;

import java.util.List;

public interface NetBalanceService {

    void updateBalances(
            List<LedgerEntry> ledgerEntries
    );

}