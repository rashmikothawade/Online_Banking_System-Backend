package com.bank.service;

import java.util.List;

//import com.bank.entity.Account;
import com.bank.entity.Customer;

public interface CustomerService {
	
	public Customer getCustomerById(Long customerId);
	public List<Customer> getAllCustomer();
	public void addCustomer(Customer c);	//savePostMApping
	public void deleteCustomer(Long customerId);
//	public List<Account> getAccountsByCId(Long customerId);
	Customer login(String email, String password);
	
	public Customer updateProfile(Long customerId, Customer c);
	
	

}
