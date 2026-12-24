package com.bank.service;

import java.util.List;

import com.bank.entity.Account;
//import com.bank.entity.Customer;

public interface AccountService {

	public  List<Account> getById(Long customerId);
	public List<Account> getAllAccount();
	public void addAccount(Long customerId,Account a);
	public void deleteAccount(Long customerId);
	public Account updateAccount(Long accountNumber,Account a);
	public Account getAccountByaccNo(Long accountNumber);
	
}
