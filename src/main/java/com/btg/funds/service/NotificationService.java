package com.btg.funds.service;

import com.btg.funds.domain.AppUser;
import com.btg.funds.domain.Fund;

import java.math.BigDecimal;

public interface NotificationService {
    void notifySubscription(AppUser user, Fund fund, BigDecimal amount);
}
