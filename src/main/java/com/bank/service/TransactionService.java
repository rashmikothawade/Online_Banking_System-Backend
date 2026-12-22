package com.bank.service;

import java.util.List;

import com.bank.entity.Account;
import com.bank.entity.TransactionHistory;

public interface TransactionService {

	public String deposite(Long accountNumber,Double amount);
	
	public String withdraw(Long accountNumber, Double amount);
	
//	public double checkBalance(Long accountNumber);
	public String saveTransaction(Account acc, Double amount,Double balance, String type);
	
	public List<TransactionHistory> getTransactionHistory(Long accountNumber);
}
