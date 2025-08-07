package com.digitalbank.account_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digitalbank.account_service.model.Account;
import com.digitalbank.account_service.repository.AccountRepository;
@Service
public class AccountServiceImpl implements AccountService{
	@Autowired
	private AccountRepository accountRepository;

	@Override
	public Account createAccount(Account account) {
		// TODO Auto-generated method stub
		return accountRepository.save(account);
	}

	@Override
	public List<Account> getAllAcounts() {
		// TODO Auto-generated method stub
		return accountRepository.findAll();
	}

	@Override
	public Optional<Account> getAccountById(Long id) {
		// TODO Auto-generated method stub
		return accountRepository.findById(id);
	}
	public Account updateAccount(Long id, Account accountDetails) {
		Account acc = accountRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Account not found"));
		acc.setAccountNumber(accountDetails.getAccountNumber());
		acc.setBalance(accountDetails.getBalance());
		acc.setId(accountDetails.getUserId());
		return accountDetails;
		
	}
	
	public void deleteAccount(Long id) {
		accountRepository.deleteById(id);
	}

}
