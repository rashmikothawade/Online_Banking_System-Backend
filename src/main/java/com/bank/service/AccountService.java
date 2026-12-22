package com.bank.service;

import java.util.List;

import com.bank.entity.Account;
//import com.bank.entity.Customer;

public interface AccountService {

	public Account getById(Long id);
	public List<Account> getAllAccount();
	public void addAccount(Long id,Account a);
	public void deleteAccount(Long id);
	public Account updateAccount(Long accountNumber,Account a);
	
}
