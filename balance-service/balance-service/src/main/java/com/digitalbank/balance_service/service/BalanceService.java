package com.digitalbank.balance_service.service;

import com.digitalbank.balance_service.dto.BalanceDTO;

public interface BalanceService {
	BalanceDTO getBalanceByAccountId(Long accountId);
	BalanceDTO updateBalance(Long accountId, Double amount);

}
