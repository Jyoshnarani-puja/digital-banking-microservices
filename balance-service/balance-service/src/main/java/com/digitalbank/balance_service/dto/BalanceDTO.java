package com.digitalbank.balance_service.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class BalanceDTO {
	@NotNull(message = "{AccountId cannot be null}")
	private Long accountId;
	@NotNull(message = "{Amount cannot be null}")
	@Min(value = 0, message = "{Amount must be zero or positive}")
	private Double amount;

}
