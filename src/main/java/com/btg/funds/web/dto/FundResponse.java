package com.btg.funds.web.dto;

import com.btg.funds.domain.Fund;
import com.btg.funds.domain.FundCategory;

import java.math.BigDecimal;

public record FundResponse(
        Long id,
        String code,
        String name,
        BigDecimal minimumAmount,
        FundCategory category
) {
    public static FundResponse from(Fund fund) {
        return new FundResponse(fund.getId(), fund.getCode(), fund.getName(), fund.getMinimumAmount(), fund.getCategory());
    }
}
