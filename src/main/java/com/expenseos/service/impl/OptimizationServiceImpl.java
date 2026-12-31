package com.expenseos.service.impl;

import com.expenseos.dto.response.optimization.OptimizationResponse;
import com.expenseos.dto.response.optimization.SettlementSuggestionResponse;
import com.expenseos.entity.NetBalance;
import com.expenseos.model.BalanceNode;
import com.expenseos.repository.ContextMemberRepository;
import com.expenseos.repository.NetBalanceRepository;
import com.expenseos.service.OptimizationService;
import com.expenseos.service.SettlementResolverService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OptimizationServiceImpl
        implements OptimizationService {

    private final NetBalanceRepository netBalanceRepository;
    private final SettlementResolverService settlementResolverService;
    private final ContextMemberRepository contextMemberRepository;

    @Override
    public OptimizationResponse getSettlementSuggestions(
            String contextId) {

        // Validate context exists
        settlementResolverService.getContext(contextId);

        List<NetBalance> balances =
                netBalanceRepository.findByContext_ContextId(
                        contextId
                );

        PriorityQueue<BalanceNode> creditors =
                createPriorityQueue();

        PriorityQueue<BalanceNode> debtors =
                createPriorityQueue();

        Map<String, String> aliasMap =
                loadAliasMap(contextId);

        populateQueues(
                balances,
                aliasMap,
                creditors,
                debtors
        );

        List<SettlementSuggestionResponse> suggestions =
                generateSuggestions(
                        creditors,
                        debtors
                );

        return OptimizationResponse.builder()
                .contextId(contextId)
                .totalTransactions(suggestions.size())
                .transactions(suggestions)
                .build();
    }

    private PriorityQueue<BalanceNode> createPriorityQueue() {

        return new PriorityQueue<>(
                Comparator.comparing(
                        BalanceNode::getBalance
                ).reversed()
        );
    }

    private void populateQueues(
            List<NetBalance> balances,
            Map<String, String> aliasMap,
            PriorityQueue<BalanceNode> creditors,
            PriorityQueue<BalanceNode> debtors) {

        for (NetBalance balance : balances) {

            BigDecimal balanceAmount =
                    balance.getBalance();

            if (balanceAmount.signum() == 0) {
                continue;
            }

            BalanceNode balanceNode =
                    new BalanceNode(
                            balance.getUser().getUserId(),
                            aliasMap.getOrDefault(
                                    balance.getUser().getUserId(),
                                    balance.getUser().getDisplayName()
                            ),
                            balanceAmount.abs()
                    );

            if (balanceAmount.signum() > 0) {
                creditors.offer(balanceNode);
            } else {
                debtors.offer(balanceNode);
            }
        }
    }

    private List<SettlementSuggestionResponse> generateSuggestions(
            PriorityQueue<BalanceNode> creditors,
            PriorityQueue<BalanceNode> debtors) {

        List<SettlementSuggestionResponse> suggestions =
                new ArrayList<>();

        while (!creditors.isEmpty()
                && !debtors.isEmpty()) {

            BalanceNode creditor =
                    creditors.poll();

            BalanceNode debtor =
                    debtors.poll();

            BigDecimal amountToSettle =
                    creditor.getBalance()
                            .min(debtor.getBalance());

            suggestions.add(
                    SettlementSuggestionResponse.builder()
                            .fromUserId(
                                    debtor.getUserId()
                            )
                            .fromDisplayName(
                                    debtor.getDisplayName()
                            )
                            .toUserId(
                                    creditor.getUserId()
                            )
                            .toDisplayName(
                                    creditor.getDisplayName()
                            )
                            .amount(
                                    amountToSettle
                            )
                            .build()
            );

            creditor.reduceBalance(
                    amountToSettle
            );

            debtor.reduceBalance(
                    amountToSettle
            );

            if (creditor.hasRemainingBalance()) {
                creditors.offer(
                        creditor
                );
            }

            if (debtor.hasRemainingBalance()) {
                debtors.offer(
                        debtor
                );
            }
        }

        return suggestions;
    }

    private Map<String, String> loadAliasMap(
            String contextId) {

        return contextMemberRepository
                .findByContext_ContextId(
                        contextId
                )
                .stream()
                .collect(
                        Collectors.toMap(
                                contextMember ->
                                        contextMember.getUser().getUserId(),
                                contextMember ->
                                        contextMember.getAliasName()
                        )
                );
    }
}