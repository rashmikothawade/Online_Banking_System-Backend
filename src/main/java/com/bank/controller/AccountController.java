package com.bank.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.Account;
import com.bank.service.AccountServiceImpl;

@RequestMapping("/account")
@RestController
public class AccountController {

	AccountServiceImpl as;

	public AccountController(AccountServiceImpl as) {
		this.as = as;
	}

	@PostMapping("/{id}")
	public String addAccount(@PathVariable Long id, @RequestBody Account a) {
		as.addAccount(id, a);
		return "Added Account Successfully..!!!";
	}

	@GetMapping("/{id}")
	public Account getAccountById(@PathVariable Long id) {
		Account a = as.getById(id);
		return a;
	}

	@GetMapping
	public List<Account> getAllAccounts() {
		List<Account> accList = as.getAllAccount();
		return accList;
	}

	@DeleteMapping("/{id}")
	public void deleteAccount(@PathVariable Long id) {
		as.deleteAccount(id);
	}

}
