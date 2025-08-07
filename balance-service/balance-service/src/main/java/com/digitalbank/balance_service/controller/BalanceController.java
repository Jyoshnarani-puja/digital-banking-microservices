package com.digitalbank.balance_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.digitalbank.balance_service.dto.BalanceDTO;
import com.digitalbank.balance_service.service.BalanceService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/balances")
public class BalanceController {
	@Autowired
	private BalanceService balanceService;
	@GetMapping("/{accountId}")
	public ResponseEntity<BalanceDTO> getBalance(@PathVariable Long accountId) {
		return ResponseEntity.ok(balanceService.getBalanceByAccountId(accountId));
		
	}
	@PutMapping("/{accountId}")
	public ResponseEntity<BalanceDTO> updateBalance(@PathVariable Long accountId, @Valid @RequestBody BalanceDTO dto) {
		return ResponseEntity.ok(balanceService.updateBalance(accountId, dto.getAmount()));
		
	}

}
