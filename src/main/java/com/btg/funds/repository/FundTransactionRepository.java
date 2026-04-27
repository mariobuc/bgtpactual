package com.btg.funds.repository;

import com.btg.funds.domain.FundTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FundTransactionRepository extends JpaRepository<FundTransaction, Long> {
    List<FundTransaction> findByUserEmailOrderByCreatedAtDesc(String email);
}
