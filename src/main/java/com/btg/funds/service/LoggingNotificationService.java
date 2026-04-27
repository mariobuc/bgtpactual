package com.btg.funds.service;

import com.btg.funds.domain.AppUser;
import com.btg.funds.domain.Fund;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class LoggingNotificationService implements NotificationService {

    private static final Logger log = LoggerFactory.getLogger(LoggingNotificationService.class);

    @Override
    public void notifySubscription(AppUser user, Fund fund, BigDecimal amount) {
        String channel = user.getPreferredChannel().name();
        log.info("Notification sent by {} to {} for fund {} and amount {}",
                channel, user.getEmail(), fund.getName(), amount);
    }
}
