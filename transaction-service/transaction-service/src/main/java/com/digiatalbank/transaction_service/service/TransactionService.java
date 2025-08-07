package com.digiatalbank.transaction_service.service;

import java.util.List;
import java.util.Optional;

import com.digiatalbank.transaction_service.entity.Transaction;

public interface TransactionService {
	Transaction createTransaction(Transaction transaction);
	List<Transaction> getAllTransactions();
	Optional<Transaction> getTransactionById(Long id);

}
