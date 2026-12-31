package com.expenseos.service.impl;

import com.expenseos.entity.AppUser;
import com.expenseos.entity.LedgerEntry;
import com.expenseos.entity.NetBalance;
import com.expenseos.exception.ValidationException;
import com.expenseos.exception.ledger.InvalidLedgerContextException;
import com.expenseos.repository.NetBalanceRepository;
import com.expenseos.service.NetBalanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class NetBalanceServiceImpl
        implements NetBalanceService {

    private final NetBalanceRepository netBalanceRepository;

    @Override
    public void applyLedgerEntries(
            List<LedgerEntry> ledgerEntries) {

        if (ledgerEntries == null || ledgerEntries.isEmpty()) {
            return;
        }

        validateSingleContext(ledgerEntries);

        String contextId =
                ledgerEntries.get(0)
                        .getContext()
                        .getContextId();

        LocalDateTime now = LocalDateTime.now();

        Map<String, NetBalance> balanceMap =
                loadBalanceMap(contextId);

        for (LedgerEntry ledgerEntry : ledgerEntries) {

            updateUserBalance(
                    balanceMap,
                    ledgerEntry.getFromUser(),
                    ledgerEntry.getAmount().negate(),
                    ledgerEntry,
                    now
            );

            updateUserBalance(
                    balanceMap,
                    ledgerEntry.getToUser(),
                    ledgerEntry.getAmount(),
                    ledgerEntry,
                    now
            );
        }

        netBalanceRepository.saveAll(
                balanceMap.values()
        );
    }

    private Map<String, NetBalance> loadBalanceMap(
            String contextId) {

        return netBalanceRepository
                .findByContext_ContextId(contextId)
                .stream()
                .collect(Collectors.toMap(
                        balance -> balance.getUser().getUserId(),
                        Function.identity()
                ));
    }

    private void updateUserBalance(
            Map<String, NetBalance> balanceMap,
            AppUser user,
            BigDecimal amount,
            LedgerEntry ledgerEntry,
            LocalDateTime now) {

        NetBalance balance =
                balanceMap.computeIfAbsent(
                        user.getUserId(),
                        key -> createNewBalance(
                                ledgerEntry,
                                user,
                                now
                        )
                );

        balance.setBalance(
                balance.getBalance().add(amount)
        );

        balance.setUpdatedAt(now);
    }

    private NetBalance createNewBalance(
            LedgerEntry ledgerEntry,
            AppUser user,
            LocalDateTime now) {

        return NetBalance.builder()
                .netBalanceId(UUID.randomUUID().toString())
                .context(ledgerEntry.getContext())
                .user(user)
                .balance(BigDecimal.ZERO)
                .updatedAt(now)
                .build();
    }

    private void validateSingleContext(
            List<LedgerEntry> ledgerEntries) {

        String contextId =
                ledgerEntries.get(0)
                        .getContext()
                        .getContextId();

        boolean multipleContexts =
                ledgerEntries.stream()
                        .anyMatch(entry ->
                                !contextId.equals(
                                        entry.getContext().getContextId()
                                ));

        if (multipleContexts) {
            throw new InvalidLedgerContextException();
        }
    }

    @Override
    @Transactional(readOnly = true)
    public NetBalance getNetBalance(
            String contextId,
            String userId) {

        return netBalanceRepository
                .findByContext_ContextIdAndUser_UserId(
                        contextId,
                        userId
                )
                .orElseThrow(() ->
                        new ValidationException(
                                "Net balance not found for user."
                        )
                );
    }
}