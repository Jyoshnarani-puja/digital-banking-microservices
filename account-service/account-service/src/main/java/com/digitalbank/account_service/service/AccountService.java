package com.digitalbank.account_service.service;

import java.util.List;
import java.util.Optional;

import com.digitalbank.account_service.model.Account;


public interface AccountService {
	Account createAccount(Account account);
	List<Account> getAllAcounts();
	Optional<Account> getAccountById(Long id);
	Account updateAccount(Long id, Account account);
	void deleteAccount(Long id);
}
