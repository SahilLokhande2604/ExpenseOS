package com.expenseos.mapper.impl;

import com.expenseos.entity.AppUser;
import com.expenseos.entity.Expense;
import com.expenseos.entity.LedgerEntry;
import com.expenseos.entity.Settlement;
import com.expenseos.enums.LedgerEntryStatus;
import com.expenseos.enums.LedgerEntryType;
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

        return LedgerEntry.builder()
                .ledgerEntryId(UUID.randomUUID().toString())
                .referenceType(ReferenceType.EXPENSE)
                .referenceId(expense.getExpenseId())
                .entryType(LedgerEntryType.ORIGINAL)
                .entryStatus(LedgerEntryStatus.ACTIVE)
                .reversedLedgerEntry(null)
                .context(expense.getContext())
                .fromUser(fromUser)
                .toUser(toUser)
                .amount(amount)
                .createdAt(LocalDateTime.now())
                .build();
    }

    @Override
    public LedgerEntry toReverseLedgerEntry(
            LedgerEntry original) {

        return LedgerEntry.builder()
                .ledgerEntryId(UUID.randomUUID().toString())
                .referenceType(original.getReferenceType())
                .referenceId(original.getReferenceId())
                .entryType(LedgerEntryType.REVERSAL)
                .entryStatus(LedgerEntryStatus.ACTIVE)
                .reversedLedgerEntry(original)
                .context(original.getContext())
                .fromUser(original.getToUser())
                .toUser(original.getFromUser())
                .amount(original.getAmount())
                .createdAt(LocalDateTime.now())
                .build();
    }

    @Override
    public LedgerEntry toSettlementLedgerEntry(
            Settlement settlement) {

        return LedgerEntry.builder()
                .ledgerEntryId(UUID.randomUUID().toString())
                .referenceType(ReferenceType.SETTLEMENT)
                .referenceId(settlement.getSettlementId())
                .entryType(LedgerEntryType.ORIGINAL)
                .entryStatus(LedgerEntryStatus.ACTIVE)
                .context(settlement.getContext())

                // Settlement reverses debt
                .fromUser(settlement.getPaidTo())
                .toUser(settlement.getPaidBy())

                .amount(settlement.getAmount())
                .createdAt(LocalDateTime.now())

                .reversedLedgerEntry(null)
                .build();
    }
}