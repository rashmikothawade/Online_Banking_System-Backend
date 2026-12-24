package com.bank.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.TransactionHistory;
import com.bank.service.TransactionServiceImpl;

@CrossOrigin("*")
@RestController
@RequestMapping("/transaction")
public class TransactionController {

	TransactionServiceImpl ts;

	public TransactionController(TransactionServiceImpl ts) {
		this.ts = ts;
	}

	@PostMapping("/deposite/{accountNumber}/{amount}")
	public String deposite(@PathVariable Long accountNumber, @PathVariable Double amount) {
		return ts.deposite(accountNumber, amount);

	}

	@PostMapping("/withdraw/{accountNumber}/{amount}")
	public String withdraw(@PathVariable Long accountNumber, @PathVariable Double amount) {
		return ts.withdraw(accountNumber, amount);

	}

	@GetMapping("/{accountNumber}")
	public List<TransactionHistory> getTransactionHistory(@PathVariable Long accountNumber) {
		return ts.getTransactionHistory(accountNumber);

	}

}
