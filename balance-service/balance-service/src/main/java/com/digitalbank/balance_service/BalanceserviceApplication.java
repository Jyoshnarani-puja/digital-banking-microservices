package com.digitalbank.balance_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class BalanceserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(BalanceserviceApplication.class, args);
	}

}
