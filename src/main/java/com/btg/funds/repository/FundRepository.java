package com.btg.funds.repository;

import com.btg.funds.domain.Fund;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FundRepository extends JpaRepository<Fund, Long> {
    Optional<Fund> findByCode(String code);
}
