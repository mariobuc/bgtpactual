package com.btg.funds.config;

import com.btg.funds.domain.AppUser;
import com.btg.funds.domain.NotificationChannel;
import com.btg.funds.domain.UserRole;
import com.btg.funds.repository.AppUserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedAdmin(AppUserRepository userRepository,
                                PasswordEncoder passwordEncoder,
                                @Value("${app.bootstrap.admin-email:admin@btg.com}") String adminEmail,
                                @Value("${app.bootstrap.admin-password:Admin123!}") String adminPassword) {
        return args -> {
            if (userRepository.existsByEmail(adminEmail)) {
                return;
            }
            AppUser admin = new AppUser(
                    adminEmail,
                    "BTG Administrator",
                    "3000000001",
                    NotificationChannel.EMAIL,
                    UserRole.ADMIN,
                    passwordEncoder.encode(adminPassword),
                    new BigDecimal("500000")
            );
            userRepository.save(admin);
        };
    }
}
