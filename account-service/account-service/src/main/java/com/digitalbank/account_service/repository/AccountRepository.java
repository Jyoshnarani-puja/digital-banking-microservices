package com.digitalbank.account_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.digitalbank.account_service.model.Account;

public interface AccountRepository extends JpaRepository<Account, Long>{
	Account findByAccountNumber(String accountNumber);

}
