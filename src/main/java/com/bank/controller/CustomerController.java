package com.bank.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.dto.LoginRequest;
import com.bank.entity.Customer;
import com.bank.service.CustomerServiceImpl;

import jakarta.validation.Valid;
@CrossOrigin("*")
@RestController
@RequestMapping("/customer")
public class CustomerController {

	CustomerServiceImpl cs;

	public CustomerController(CustomerServiceImpl cs) {
		this.cs = cs;
	}

	@PostMapping
	public String AddCustomer(@Valid @RequestBody Customer c) {
		cs.addCustomer(c);
		return "Customer Added Successful..!!";
	}

	@GetMapping("/{customerId}")
	public Customer getCustomerById(@PathVariable Long customerId) {
		Customer c = cs.getCustomerById(customerId);
		return c;
	}

	@PostMapping("/login")
	public Customer login(@RequestBody LoginRequest request) {
		  Customer c = cs.login(request.getEmail(), request.getPassword());

		    if (c == null) {
		        throw new RuntimeException("Invalid Email or Password");
		    }

		    return c;
//
//		return cs.login(request.getEmail(), request.getPassword());
	}

	@GetMapping
	public List<Customer> getAllCustomer() {
		List<Customer> custList = cs.getAllCustomer();
		return custList;
	}

	@DeleteMapping("/delete/{customerId}")
	public void deleteCustomer(@PathVariable Long customerId) {
		cs.deleteCustomer(customerId);
	}

	@PutMapping("/update/{customerId}")
	public Customer updateProfile(@PathVariable Long customerId, @RequestBody Customer c) {
		
		return cs.updateProfile(customerId, c);
	}
}
