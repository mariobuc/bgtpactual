package com.btg.funds.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "app_users")
public class AppUser extends AuditableEntity {

    @Column(nullable = false, unique = true, length = 120)
    private String email;

    @Column(nullable = false, length = 150)
    private String fullName;

    @Column(nullable = false, length = 40)
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private NotificationChannel preferredChannel;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private UserRole role;

    @Column(name = "password_hash", nullable = false, length = 120)
    private String passwordHash;

    @Column(nullable = false, precision = 19, scale = 0)
    private BigDecimal balance;

    protected AppUser() {
    }

    public AppUser(String email, String fullName, String phoneNumber, NotificationChannel preferredChannel,
                   UserRole role, String passwordHash, BigDecimal balance) {
        this.email = email;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.preferredChannel = preferredChannel;
        this.role = role;
        this.passwordHash = passwordHash;
        this.balance = balance;
    }

    public String getEmail() {
        return email;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public NotificationChannel getPreferredChannel() {
        return preferredChannel;
    }

    public UserRole getRole() {
        return role;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void increaseBalance(BigDecimal amount) {
        this.balance = this.balance.add(amount);
    }

    public void decreaseBalance(BigDecimal amount) {
        this.balance = this.balance.subtract(amount);
    }
}
