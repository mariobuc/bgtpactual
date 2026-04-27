package com.btg.funds.service;

import com.btg.funds.domain.AppUser;
import com.btg.funds.domain.NotificationChannel;
import com.btg.funds.domain.UserRole;
import com.btg.funds.exception.BusinessRuleException;
import com.btg.funds.repository.AppUserRepository;
import com.btg.funds.web.dto.AuthResponse;
import com.btg.funds.web.dto.LoginRequest;
import com.btg.funds.web.dto.RegisterRequest;
import com.btg.funds.web.dto.UserResponse;
import com.btg.funds.security.JwtTokenService;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Locale;

@Service
public class AuthService {

    private static final BigDecimal INITIAL_BALANCE = new BigDecimal("500000");

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwtTokenService;

    public AuthService(AppUserRepository userRepository, PasswordEncoder passwordEncoder, JwtTokenService jwtTokenService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenService = jwtTokenService;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new BusinessRuleException("The email is already registered");
        }

        AppUser user = new AppUser(
                request.email().toLowerCase(Locale.ROOT),
                request.fullName(),
                request.phoneNumber(),
                request.preferredChannel(),
                UserRole.USER,
                passwordEncoder.encode(request.password()),
                INITIAL_BALANCE
        );
        AppUser saved = userRepository.save(user);
        return new AuthResponse(jwtTokenService.generateToken(saved), UserResponse.from(saved));
    }

    public AuthResponse login(LoginRequest request) {
        AppUser user = userRepository.findByEmail(request.email().toLowerCase(Locale.ROOT))
                .orElseThrow(() -> new BusinessRuleException("Invalid credentials"));
        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new BusinessRuleException("Invalid credentials");
        }
        return new AuthResponse(jwtTokenService.generateToken(user), UserResponse.from(user));
    }
}
