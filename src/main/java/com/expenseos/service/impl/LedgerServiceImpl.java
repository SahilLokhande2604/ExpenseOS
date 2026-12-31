package com.expenseos.service.impl;

import com.expenseos.entity.*;
import com.expenseos.enums.LedgerEntryStatus;
import com.expenseos.enums.LedgerEntryType;
import com.expenseos.enums.ReferenceType;
import com.expenseos.mapper.LedgerEntryMapper;
import com.expenseos.repository.LedgerEntryRepository;
import com.expenseos.service.LedgerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class LedgerServiceImpl
        implements LedgerService {

    private final LedgerEntryRepository ledgerEntryRepository;
    private final LedgerEntryMapper ledgerEntryMapper;

    @Override
    public List<LedgerEntry> createExpenseLedgerEntries(
            Expense expense,
            List<ExpenseShare> shares) {

        AppUser payer = expense.getPaidBy();

        List<LedgerEntry> ledgerEntries = new ArrayList<>();

        for (ExpenseShare share : shares) {

            AppUser participant = share.getUser();

            if (participant.getUserId().equals(payer.getUserId())) {
                continue;
            }

            ledgerEntries.add(
                    ledgerEntryMapper.toExpenseLedgerEntry(
                            expense,
                            participant,
                            payer,
                            share.getOwedAmount()
                    )
            );
        }

        return ledgerEntries;
    }

    @Override
    public List<LedgerEntry> saveLedgerEntries(
            List<LedgerEntry> ledgerEntries) {

        if (ledgerEntries == null || ledgerEntries.isEmpty()) {
            return List.of();
        }

        return ledgerEntryRepository.saveAll(
                ledgerEntries
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<LedgerEntry> getOriginalExpenseLedgerEntries(
            String expenseId) {

        return ledgerEntryRepository
                .findByReferenceTypeAndReferenceIdAndEntryTypeAndEntryStatusOrderByCreatedAtAsc(
                        ReferenceType.EXPENSE,
                        expenseId,
                        LedgerEntryType.ORIGINAL,
                        LedgerEntryStatus.ACTIVE
                );
    }

    @Override
    public List<LedgerEntry> createReverseEntries(
            List<LedgerEntry> originalEntries) {

        List<LedgerEntry> reverseEntries = new ArrayList<>();

        for (LedgerEntry original : originalEntries) {

            reverseEntries.add(
                    ledgerEntryMapper.toReverseLedgerEntry(
                            original
                    )
            );
        }

        return reverseEntries;
    }

    @Override
    public List<LedgerEntry> reverseExpenseLedgerEntries(
            String expenseId) {

        List<LedgerEntry> originalEntries =
                getOriginalExpenseLedgerEntries(
                        expenseId
                );

        if (originalEntries.isEmpty()) {
            return List.of();
        }

        originalEntries.forEach(entry ->
                entry.setEntryStatus(
                        LedgerEntryStatus.REVERSED
                )
        );

        ledgerEntryRepository.saveAll(
                originalEntries
        );

        List<LedgerEntry> reverseEntries =
                createReverseEntries(
                        originalEntries
                );

        return saveLedgerEntries(
                reverseEntries
        );
    }

    @Override
    public List<LedgerEntry> createSettlementLedgerEntries(
            Settlement settlement) {

        return List.of(
                ledgerEntryMapper.toSettlementLedgerEntry(
                        settlement
                )
        );
    }

}