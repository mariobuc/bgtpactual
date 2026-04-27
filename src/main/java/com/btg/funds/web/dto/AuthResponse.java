package com.btg.funds.web.dto;

public record AuthResponse(
        String token,
        UserResponse user
) {
}
