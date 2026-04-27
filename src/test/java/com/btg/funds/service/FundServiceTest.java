package com.btg.funds.service;

import com.btg.funds.domain.AppUser;
import com.btg.funds.domain.Fund;
import com.btg.funds.domain.FundCategory;
import com.btg.funds.domain.NotificationChannel;
import com.btg.funds.domain.UserRole;
import com.btg.funds.exception.InsufficientFundsException;
import com.btg.funds.repository.AppUserRepository;
import com.btg.funds.repository.FundRepository;
import com.btg.funds.repository.FundSubscriptionRepository;
import com.btg.funds.repository.FundTransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FundServiceTest {

    @Mock private AppUserRepository userRepository;
    @Mock private FundRepository fundRepository;
    @Mock private FundSubscriptionRepository subscriptionRepository;
    @Mock private FundTransactionRepository transactionRepository;

    private FundService fundService;

    @BeforeEach
    void setUp() {
        fundService = new FundService(userRepository, fundRepository, subscriptionRepository, transactionRepository, new LoggingNotificationService());
    }

    @Test
    void shouldRejectSubscriptionWhenBalanceIsInsufficient() {
        AppUser user = new AppUser("client@btg.com", "Client", "3000000000", NotificationChannel.EMAIL, UserRole.USER,
                new BCryptPasswordEncoder().encode("Password123"), new BigDecimal("50000"));
        Fund fund = fund();
        when(userRepository.findByEmail("client@btg.com")).thenReturn(Optional.of(user));
        when(fundRepository.findById(1L)).thenReturn(Optional.of(fund));
        when(subscriptionRepository.findByUserEmailAndFundIdAndActiveTrue("client@btg.com", 1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> fundService.subscribe("client@btg.com", 1L))
                .isInstanceOf(InsufficientFundsException.class)
                .hasMessage("No tiene saldo disponible para vincularse al fondo FPV_BTG_PACTUAL_RECAUDADORA");
    }

    @Test
    void shouldCreateSubscriptionAndDeductBalance() {
        AppUser user = user();
        user.increaseBalance(new BigDecimal("250000"));
        Fund fund = fund();
        when(userRepository.findByEmail("client@btg.com")).thenReturn(Optional.of(user));
        when(fundRepository.findById(1L)).thenReturn(Optional.of(fund));
        when(subscriptionRepository.findByUserEmailAndFundIdAndActiveTrue("client@btg.com", 1L)).thenReturn(Optional.empty());
        when(userRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        when(subscriptionRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        when(transactionRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        var response = fundService.subscribe("client@btg.com", 1L);

        assertThat(response.currentBalance()).isEqualTo(new BigDecimal("675000"));
    }

    private AppUser user() {
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        return new AppUser("client@btg.com", "Client", "3000000000", NotificationChannel.EMAIL, UserRole.USER,
                encoder.encode("Password123"), new BigDecimal("500000"));
    }

    private Fund fund() {
        return new Fund("FPV_BTG_PACTUAL_RECAUDADORA", "FPV_BTG_PACTUAL_RECAUDADORA", new BigDecimal("75000"), FundCategory.FPV);
    }
}
