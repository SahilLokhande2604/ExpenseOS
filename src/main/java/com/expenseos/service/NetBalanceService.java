package com.expenseos.service;

import com.expenseos.entity.LedgerEntry;

import java.util.List;

public interface NetBalanceService {

    void applyLedgerEntries(
            List<LedgerEntry> ledgerEntries
    );

}