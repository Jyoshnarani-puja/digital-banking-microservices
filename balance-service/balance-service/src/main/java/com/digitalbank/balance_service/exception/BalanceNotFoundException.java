package com.digitalbank.balance_service.exception;

public class BalanceNotFoundException extends RuntimeException{
	public BalanceNotFoundException(String message) {
		super(message);
	}

}
