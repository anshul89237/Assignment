package com.lpu.ClassPractice.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.lpu.ClassPractice.Entity.Customer;
import com.lpu.ClassPractice.Repository.CustomerRepository;

@Service
public class CustomerService {
	
	private final CustomerRepository repository;
	private final PasswordEncoder encoder;
	
	public CustomerService(CustomerRepository repository, PasswordEncoder encoder) {
		super();
		this.repository = repository;
		this.encoder = encoder;
	}


	public Customer saveCustomer(Customer customer)
	{
		String encodedPass = encoder.encode(customer.getPassword());
		customer.setPassword(encodedPass);
		return repository.save(customer);
	}
	
	@PostAuthorize("returnObject.username == authentication.username")
	public Customer findCustomerById(int id)
	{
		return repository.findById(id).get();
	}
	
	public void deleteCustomerById(int id)
	{
		repository.deleteById(id);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	public List<Customer> findAllCustomer()
	{
		return repository.findAll();
	}
}
