package com.fn.fortyNexus.repository;

import com.fn.fortyNexus.entity.Risk;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RiskRepository extends JpaRepository<Risk, Long> {

    Optional<Risk> findByRiskId(String riskId);

}

