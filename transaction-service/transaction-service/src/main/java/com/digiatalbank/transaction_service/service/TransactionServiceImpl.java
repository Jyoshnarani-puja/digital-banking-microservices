package com.digiatalbank.transaction_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digiatalbank.transaction_service.entity.Transaction;
import com.digiatalbank.transaction_service.exception.TransactionNotFoundException;
import com.digiatalbank.transaction_service.repository.TransactionRepository;

@Service
public class TransactionServiceImpl implements TransactionService{
	@Autowired
	private TransactionRepository transactionRepository;

	@Override
	public Transaction createTransaction(Transaction transaction) {
		// TODO Auto-generated method stub
		return transactionRepository.save(transaction);
	}

	@Override
	public List<Transaction> getAllTransactions() {
		// TODO Auto-generated method stub
		return transactionRepository.findAll();
	}

	@Override
	public Optional<Transaction> getTransactionById(Long id) {
		// TODO Auto-generated method stub
		return transactionRepository.findById(id);
	}

}
