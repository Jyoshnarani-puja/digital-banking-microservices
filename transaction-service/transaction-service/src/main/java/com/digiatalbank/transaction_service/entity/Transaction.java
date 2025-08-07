package com.digiatalbank.transaction_service.entity;

import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
@Entity
@Table(name = "transactions")
public class Transaction {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@NotNull(message ="Account Id cannot be null")
	private Long accountId;
	@NotNull(message = "Account cannot be null")
	@Min(value = 1, message = "Amount must be greater than zero")
	private Double amount;
	@Enumerated(EnumType.STRING)
	@NotNull(message = "Transaction type is required")
	private TransactionType transactionType; 
	private LocalDateTime timestamp;
	private String description;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getAccountId() {
		return accountId;
	}
	public void setAccountId(Long accountId) {
		this.accountId = accountId;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public TransactionType getTransactionType() {
		return transactionType;
	}
	public void setTransactionType(TransactionType transactionType) {
		this.transactionType = transactionType;
	}
	public LocalDateTime getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Transaction(Long id, Long accountId, Double amount, TransactionType transactionType, LocalDateTime timestamp,
			String description) {
		super();
		this.id = id;
		this.accountId = accountId;
		this.amount = amount;
		this.transactionType = transactionType;
		this.timestamp = timestamp;
		this.description = description;
	}
	
	

}
