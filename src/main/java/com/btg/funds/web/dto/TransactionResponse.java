package com.btg.funds.web.dto;

import com.btg.funds.domain.FundTransaction;
import com.btg.funds.domain.TransactionType;

import java.math.BigDecimal;
import java.time.Instant;

public record TransactionResponse(
        String transactionId,
        Long fundId,
        String fundName,
        TransactionType type,
        BigDecimal amount,
        BigDecimal balanceBefore,
        BigDecimal balanceAfter,
        Instant createdAt
) {
    public static TransactionResponse from(FundTransaction transaction) {
        return new TransactionResponse(
                transaction.getTransactionId(),
                transaction.getFund().getId(),
                transaction.getFund().getName(),
                transaction.getType(),
                transaction.getAmount(),
                transaction.getBalanceBefore(),
                transaction.getBalanceAfter(),
                transaction.getCreatedAt()
        );
    }
}
