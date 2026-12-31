package com.expenseos.service;

import com.expenseos.entity.Expense;
import com.expenseos.entity.ExpenseShare;
import com.expenseos.entity.LedgerEntry;
import com.expenseos.entity.Settlement;

import java.util.List;

public interface LedgerService {

    List<LedgerEntry> createExpenseLedgerEntries(
            Expense expense,
            List<ExpenseShare> shares
    );

    List<LedgerEntry> saveLedgerEntries(
            List<LedgerEntry> ledgerEntries
    );

    List<LedgerEntry> getOriginalExpenseLedgerEntries(
            String expenseId
    );

    List<LedgerEntry> createReverseEntries(
            List<LedgerEntry> originalEntries
    );

    List<LedgerEntry> reverseExpenseLedgerEntries(
            String expenseId
    );

    List<LedgerEntry> createSettlementLedgerEntries(
            Settlement settlement
    );
}