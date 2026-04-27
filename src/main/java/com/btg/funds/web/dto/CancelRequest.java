package com.btg.funds.web.dto;

import jakarta.validation.constraints.NotNull;

public record CancelRequest(
        @NotNull Long fundId
) {
}
