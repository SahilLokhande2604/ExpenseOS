package com.expenseos.service;

import com.expenseos.entity.Expense;
import com.expenseos.entity.ExpenseShare;
import com.expenseos.entity.LedgerEntry;

import java.util.List;

public interface LedgerService {

    List<LedgerEntry> createExpenseLedgerEntries(
            Expense expense,
            List<ExpenseShare> shares
    );

}