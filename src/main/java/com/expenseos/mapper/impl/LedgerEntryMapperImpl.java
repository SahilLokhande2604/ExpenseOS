package com.expenseos.mapper.impl;

import com.expenseos.entity.AppUser;
import com.expenseos.entity.Expense;
import com.expenseos.entity.LedgerEntry;
import com.expenseos.enums.ReferenceType;
import com.expenseos.mapper.LedgerEntryMapper;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;
import java.math.BigDecimal;

@Component
public class LedgerEntryMapperImpl
        implements LedgerEntryMapper {

    @Override
    public LedgerEntry toExpenseLedgerEntry(
            Expense expense,
            AppUser fromUser,
            AppUser toUser,
            BigDecimal amount) {

        LedgerEntry ledgerEntry = new LedgerEntry();

        ledgerEntry.setLedgerEntryId(
                UUID.randomUUID().toString()
        );

        ledgerEntry.setReferenceType(
                ReferenceType.EXPENSE
        );

        ledgerEntry.setReferenceId(
                expense.getExpenseId()
        );

        ledgerEntry.setContext(
                expense.getContext()
        );

        ledgerEntry.setFromUser(
                fromUser
        );

        ledgerEntry.setToUser(
                toUser
        );

        ledgerEntry.setAmount(
                amount
        );

        ledgerEntry.setCreatedAt(
                LocalDateTime.now()
        );

        return ledgerEntry;
    }
}