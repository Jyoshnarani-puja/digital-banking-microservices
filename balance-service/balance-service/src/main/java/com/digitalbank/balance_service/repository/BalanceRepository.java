package com.digitalbank.balance_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.digitalbank.balance_service.entity.Balance;
import java.util.List;


public interface BalanceRepository extends JpaRepository<Balance, Long>{
	Optional<Balance> findByAccountId(Long accountId);

}
