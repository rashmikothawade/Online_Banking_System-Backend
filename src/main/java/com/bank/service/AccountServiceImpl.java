package com.bank.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bank.entity.Account;
import com.bank.entity.Customer;
import com.bank.repository.AccountRepository;
import com.bank.repository.CustomerRepository;

@Service
public class AccountServiceImpl implements AccountService {

	AccountRepository ar;
	CustomerRepository cr;
//	TransactionService ts;

	public AccountServiceImpl(AccountRepository ar, CustomerRepository cr) {
		this.ar = ar;
		this.cr = cr;

	}

	@Override
	public void deleteAccount(Long customerId) {
		ar.deleteById(customerId);

	}

	@Override
	public List<Account> getAllAccount() {
		List<Account> accList = ar.findAll();
		return accList;
	}

	@Override
	public List <Account> getById(Long customerId) {

		return ar.findByCustomer_CustomerId(customerId);
//		return ar.findById(customerId).orElseThrow(() -> new RuntimeException("Account Not Found"));
		
	}

	@Override
	public void addAccount(Long customerId, Account a) {

		Customer co = cr.findById(customerId).orElseThrow(() -> new RuntimeException("Customer Not Found"));
		a.setAccountStatus("ACTIVE");
		a.setAccountCreatedAt(LocalDateTime.now());
		a.setCustomer(co);
		ar.save(a);

	}
	
	@Override
	public Account updateAccount(Long accountNumber, Account a) {
		Account old=ar.findById(accountNumber).get();
		old.setAccountType(a.getAccountType());
		old.setAccountStatus(a.getAccountStatus());
		old.setAccountStatus(a.getAccountStatus());
		return ar.save(old);
	}

	@Override
	public Account getAccountByaccNo(Long accountNumber) {
		
		return ar.findAccountByAccountNumber(accountNumber);
	}
}
