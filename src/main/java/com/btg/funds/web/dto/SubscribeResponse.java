package com.btg.funds.web.dto;

import com.btg.funds.domain.FundTransaction;

import java.math.BigDecimal;

public record SubscribeResponse(
        TransactionResponse transaction,
        BigDecimal currentBalance
) {
    public static SubscribeResponse from(FundTransaction transaction, BigDecimal balance) {
        return new SubscribeResponse(TransactionResponse.from(transaction), balance);
    }
}
