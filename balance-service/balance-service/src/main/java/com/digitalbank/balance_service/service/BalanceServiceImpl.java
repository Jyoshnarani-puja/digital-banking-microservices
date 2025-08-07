package com.digitalbank.balance_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.digitalbank.balance_service.dto.BalanceDTO;
import com.digitalbank.balance_service.entity.Balance;
import com.digitalbank.balance_service.exception.BalanceNotFoundException;
import com.digitalbank.balance_service.repository.BalanceRepository;
@Service
public class BalanceServiceImpl implements BalanceService{
	@Autowired
	private BalanceRepository balanceRepository;

	@Override
	@Cacheable(value = "balances", key = "#accountId")
	public BalanceDTO getBalanceByAccountId(Long accountId) {
		Balance balance = balanceRepository.findByAccountId(accountId)
				.orElseThrow(() -> new BalanceNotFoundException("Balance not found for account:" + accountId));
		// TODO Auto-generated method stub
		return toDTO(balance);
	}
	

	@Override
	@CachePut(value = "balances", key = "#accountId")
	public BalanceDTO updateBalance(Long accountId, Double amount) {
		if (amount < 0) throw new IllegalArgumentException("Amount cannot be negative");
		Balance balance = balanceRepository.findByAccountId(accountId)
				.orElse(new Balance(null, accountId, 0.0));
			
		balance.setAmount(amount);
		balanceRepository.save(balance);
		
		// TODO Auto-generated method stub
		return toDTO(balance);
	}
	@CacheEvict(value = "balances", key = "#accountId")
	public void deleteBalance(Long accountId) {
		balanceRepository.deleteById(accountId);
	}
	public static BalanceDTO toDTO(Balance balance) {
		return new BalanceDTO(balance.getAccountId(), balance.getAmount());
		
		
	}

}
