package com.bank.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.Account;
import com.bank.entity.Customer;
import com.bank.repository.AccountRepository;
import com.bank.repository.CustomerRepository;
import com.bank.service.AccountServiceImpl;
import com.bank.service.CustomerServiceImpl;

@CrossOrigin("*")
@RestController
@RequestMapping("/admin")
public class AdminController {

	CustomerRepository cr;
	AccountServiceImpl as;
	AccountRepository ar;
	CustomerServiceImpl cs;

	public AdminController(CustomerRepository cr, AccountRepository ar, AccountServiceImpl as, CustomerServiceImpl cs) {
		this.cr = cr;
		this.as = as;
		this.ar = ar;
		this.cs = cs;
	}

	@GetMapping("/customers")
	public List<Customer> getAllCustomer() {
		List<Customer> custList = cr.findAll();
		return custList;
	}

	@GetMapping("/customer/{customerId}")
	public Customer getCustomerById(@PathVariable Long customerId) {
		Customer c = cr.findById(customerId).get();
		return c;
	}

	@DeleteMapping("/customer/{customerId}")
	public String deleteCustomer(@PathVariable Long customerId) {
		cr.deleteById(customerId);
		return "Customer Delete By Admin..!!";
	}

	@DeleteMapping("/account/{accountNumber}")
	public String deleteAccount(@PathVariable Long accountNumber) {
		ar.deleteById(accountNumber);
		return "Account Deleted By Admin..!!";
	}

	@GetMapping("/accounts/{customerId}")
	public List<Account> getAccountByCId(@PathVariable Long customerId) {
		List<Account> accList = ar.findByCustomer_CustomerId(customerId);
		return accList;
	}

	@PutMapping("/updateAccount/{accountNumber}")
	public Account updateAccount(@PathVariable Long accountNumber, @RequestBody Account a) {
		return as.updateAccount(accountNumber, a);
	}

	@PutMapping("/updatePersonProfile/{customerId}")
	public Customer updateProfile(@PathVariable Long customerId, @RequestBody Customer c) {

		return cs.updateProfile(customerId, c);
	}
	

}
