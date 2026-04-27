package com.btg.funds.web.dto;

import com.btg.funds.domain.NotificationChannel;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record RegisterRequest(
        @Email @NotBlank String email,
        @NotBlank String fullName,
        @NotBlank String phoneNumber,
        @NotNull NotificationChannel preferredChannel,
        @NotBlank @Pattern(regexp = "^.{8,}$", message = "must have at least 8 characters") String password
) {
}
