package com.expenseos.mapper;

import com.expenseos.entity.AppUser;
import com.expenseos.entity.Expense;
import com.expenseos.entity.LedgerEntry;
import com.expenseos.entity.Settlement;

import java.math.BigDecimal;

public interface LedgerEntryMapper {

    LedgerEntry toExpenseLedgerEntry(
            Expense expense,
            AppUser fromUser,
            AppUser toUser,
            BigDecimal amount
    );

    LedgerEntry toReverseLedgerEntry(
            LedgerEntry original);

    LedgerEntry toSettlementLedgerEntry(
            Settlement settlement
    );

}