package com.bank.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bank.entity.Account;
import com.bank.entity.TransactionHistory;
import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientBalanceException;
import com.bank.exception.InvalidAmountException;
import com.bank.repository.AccountRepository;
import com.bank.repository.TransactionRepository;

@Service
public class TransactionServiceImpl implements TransactionService {

	TransactionRepository tr;

	AccountRepository ar;

	public TransactionServiceImpl(TransactionRepository tr, AccountRepository ar) {
		this.tr = tr;
		this.ar = ar;
	}

	@Override
	public String deposite(Long accountNumber, Double amount) {
		if (amount == null || amount <= 0) {
			throw new InvalidAmountException("Amount must be greater than Zero");

		}
		if (amount < 200) {
		    throw new InvalidAmountException(
		        "Deposit amount must be greater than 200"
		    );
		}
		// find account
		Account acc = ar.findById(accountNumber).orElseThrow(() -> new AccountNotFoundException("Account Not Found"));

		// update balance
		Double newBalance = acc.getBalance() + amount;
		acc.setBalance(newBalance);
		// add updated account
		ar.save(acc);

		// Create transaction record
		saveTransaction(acc, amount, newBalance, "CREDIT");

		return "Amount deposited successfully";

	}

	@Override
	public String withdraw(Long accountNumber, Double amount) {

		if (amount == null || amount <= 0) {
			throw new InvalidAmountException("Amount must be greater than Zero");
		}
		if (amount < 200) {
		    throw new InvalidAmountException(
		        "Withdrawal amount must be greater than 200"
		    );
		}
		Account acc = ar.findById(accountNumber).orElseThrow(() -> new AccountNotFoundException("Account Not Found"));

		if (acc.getBalance() < amount) {
			throw new InsufficientBalanceException("Insufficient Balance");
		}

		Double newBalance = acc.getBalance() - amount;
		acc.setBalance(newBalance);
		ar.save(acc);

		saveTransaction(acc, amount, newBalance, "DEBIT");

		return "Amount Withdraw Successfully";
	}

	@Override
	public String saveTransaction(Account acc, Double amount, Double balance, String type) {

		TransactionHistory th = new TransactionHistory();

		th.setAccount(acc);
		th.setAmount(amount);
		th.setBalanceAfter(balance);
		th.setTransactionType(type);
		th.setTransactionDate(LocalDateTime.now());
		th.setStatus("SUCCESS");

		tr.save(th);

		return "Transaction Saved Successfully";
	}

	@Override
	public List<TransactionHistory> getTransactionHistory(Long accountNumber) {

		return tr.findByAccount_AccountNumber(accountNumber);
	}
	
	

}
