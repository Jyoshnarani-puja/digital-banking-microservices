package com.digiatalbank.transaction_service.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.digiatalbank.transaction_service.entity.Transaction;
import com.digiatalbank.transaction_service.service.TransactionService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/transactions")
public class TransactionController {
	@Autowired
	private TransactionService transactionService;
	
	@PostMapping 
	public ResponseEntity<Transaction> createTransaction(@Valid @RequestBody Transaction transaction) {
		Transaction saved =transactionService.createTransaction(transaction);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
		 
	 }
	@GetMapping
	 public ResponseEntity<List<Transaction>> getAllTransaction() {
		List<Transaction> tx = transactionService.getAllTransactions();
		return ResponseEntity.ok(tx);
		 
	 }
	@GetMapping("/{id}") 
	public ResponseEntity<Optional<Transaction>> getTransactionById(@PathVariable Long id) {
		Optional<Transaction> tx2 = transactionService.getTransactionById(id);
		return ResponseEntity.ok(tx2);
	}

}
