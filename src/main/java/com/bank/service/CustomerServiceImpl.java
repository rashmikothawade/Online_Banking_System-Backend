package com.bank.service;

import java.util.List;

import org.springframework.stereotype.Service;

//import com.bank.entity.Account;
import com.bank.entity.Customer;
import com.bank.repository.AccountRepository;
import com.bank.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {

	CustomerRepository cr;
	AccountRepository ar;

	public CustomerServiceImpl(CustomerRepository cr, AccountRepository ar) {
		this.cr = cr;
		this.ar = ar;
	}

	@Override
	public void addCustomer(Customer c) {
		if (cr.existsByEmail(c.getEmail())) {
			throw new RuntimeException("Email already registered!");
		}
		c.setStatus("ACTIVE");
		c.setRole("CUSTOMER");
		cr.save(c);
	}

	@Override
	public void deleteCustomer(Long customerId) {
		cr.deleteById(customerId);

	}

	@Override
	public List<Customer> getAllCustomer() {
		List<Customer> custList = cr.findAll();
		return custList;
	}

	@Override
	public Customer getCustomerById(Long customerId) {
		Customer c = cr.findById(customerId).orElseThrow(() -> new RuntimeException("Customer Not Found"));
		return c;
	}

	@Override
	public Customer login(String email, String password) {

		if (email.equals("admin@gmail.com") && password.equals("admin@123")) {

			Customer admin = new Customer();

			admin.setFirstName("Bank");
			admin.setLastName("Admin");
			admin.setEmail("admin@gmail.com");
			admin.setRole("ADMIN");

			return admin;
		}

		// Check Customer credentials in database
		Customer c = cr.findByEmailAndPassword(email, password);

		return c;
	}

	@Override
	public Customer updateProfile(Long customerId, Customer c) {
		Customer old = cr.findById(customerId).get();
		old.setFirstName(c.getFirstName());
		old.setAadharNo(c.getAadharNo());
		old.setAddress(c.getAddress());
		old.setCity(c.getCity());
		old.setDob(c.getDob());
		old.setGender(c.getGender());
		old.setLastName(c.getLastName());
		old.setMobileNo(c.getMobileNo());
		old.setPanNo(c.getPanNo());
		old.setPincode(c.getPincode());
		old.setState(c.getState());
		old.setStatus(c.getStatus());
		return cr.save(old);
	}
}
