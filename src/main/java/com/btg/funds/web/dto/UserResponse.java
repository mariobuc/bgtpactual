package com.btg.funds.web.dto;

import com.btg.funds.domain.AppUser;
import com.btg.funds.domain.NotificationChannel;
import com.btg.funds.domain.UserRole;

import java.math.BigDecimal;

public record UserResponse(
        Long id,
        String email,
        String fullName,
        String phoneNumber,
        NotificationChannel preferredChannel,
        UserRole role,
        BigDecimal balance
) {
    public static UserResponse from(AppUser user) {
        return new UserResponse(user.getId(), user.getEmail(), user.getFullName(), user.getPhoneNumber(),
                user.getPreferredChannel(), user.getRole(), user.getBalance());
    }
}
