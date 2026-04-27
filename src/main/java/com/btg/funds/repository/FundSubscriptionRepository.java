package com.btg.funds.repository;

import com.btg.funds.domain.FundSubscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FundSubscriptionRepository extends JpaRepository<FundSubscription, Long> {
    Optional<FundSubscription> findByUserEmailAndFundIdAndActiveTrue(String email, Long fundId);
}
