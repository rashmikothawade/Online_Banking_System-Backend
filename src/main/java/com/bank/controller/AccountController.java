package com.bank.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.Account;
import com.bank.service.AccountServiceImpl;

@CrossOrigin("*")
@RequestMapping("/account")
@RestController
public class AccountController {

	AccountServiceImpl as;

	public AccountController(AccountServiceImpl as) {
		this.as = as;
	}

	@PostMapping("/{customerId}")
	public String addAccount(@PathVariable Long customerId, @RequestBody Account a) {
		as.addAccount(customerId, a);
		return "Added Account Successfully..!!!";
	}

	@GetMapping("/{customerId}")
	public List <Account> getAccountById(@PathVariable Long customerId) {
		List <Account> a = as.getById(customerId);
		return a;
	}

	@GetMapping
	public List<Account> getAllAccounts() {
		List<Account> accList = as.getAllAccount();
		return accList;
	}
	
	@GetMapping("/getByAccountNumber/{accountNumber}")
	public Account getAccountByAcc(@PathVariable Long accountNumber) {
		return as.getAccountByaccNo(accountNumber);
	}

	@DeleteMapping("/{customerId}")
	public void deleteAccount(@PathVariable Long customerId) {
		as.deleteAccount(customerId);
	}

}
