package com.btg.funds.web.dto;

import jakarta.validation.constraints.NotNull;

public record SubscribeRequest(
        @NotNull Long fundId
) {
}
