package com.btg.funds.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "fund_subscriptions")
public class FundSubscription extends AuditableEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "fund_id", nullable = false)
    private Fund fund;

    @Column(nullable = false)
    private boolean active;

    @Column(name = "opened_at", nullable = false)
    private Instant openedAt;

    @Column(name = "closed_at")
    private Instant closedAt;

    protected FundSubscription() {
    }

    public FundSubscription(AppUser user, Fund fund) {
        this.user = user;
        this.fund = fund;
        this.active = true;
        this.openedAt = Instant.now();
    }

    public AppUser getUser() {
        return user;
    }

    public Fund getFund() {
        return fund;
    }

    public boolean isActive() {
        return active;
    }

    public Instant getOpenedAt() {
        return openedAt;
    }

    public Instant getClosedAt() {
        return closedAt;
    }

    public void close() {
        this.active = false;
        this.closedAt = Instant.now();
    }
}
