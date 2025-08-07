package com.digitalbank.account_service.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.digitalbank.account_service.model.Account;
import com.digitalbank.account_service.service.AccountService;
@RestController
@RequestMapping("/accounts")
public class AccountController {
	@Autowired
	private AccountService accountService;
	
	@PostMapping
	public Account createAccount(@RequestBody Account account) {
		return accountService.createAccount(account);
		
	}
	@GetMapping
	public List<Account> getAllAccount() {
		return accountService.getAllAcounts();
		
	}
	
	@GetMapping("/{id}")
	public Optional<Account> getAccountById(@PathVariable Long id) {
		return accountService.getAccountById(id);
		
	}
	@PostMapping("/{id}")
	public Account updateAccount(@PathVariable Long id, @RequestBody Account account) {
		return accountService.updateAccount(id, account);
		
	}
	@DeleteMapping("/{id}")
	public void deleteAccount(Long id) {
		accountService.deleteAccount(id);
	}

}
